package com.techassessment.usersposts.service;

import java.util.List;

import com.techassessment.usersposts.client.JsonPlaceholderClient;
import com.techassessment.usersposts.client.dto.PostDto;
import com.techassessment.usersposts.client.dto.UserDto;
import com.techassessment.usersposts.domain.Post;
import com.techassessment.usersposts.domain.User;
import com.techassessment.usersposts.repository.PostRepository;
import com.techassessment.usersposts.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * An implementation that serves data from the database,
 * lazily fetching it from the external API on first access.
 *
 * The SQL database simply acts as a cache: the first request triggers a
 * full sync from JSONPlaceholder, and every subsequent request is served
 * from the database. The refresh() method clears the cache and resyncs,
 * which is exposed to the UI as the "Refresh data" button.
 */
@Service
public class CachingUserService implements UserService {

  private final JsonPlaceholderClient client;
  private final UserRepository userRepository;
  private final PostRepository postRepository;

  /**
   * Wires the external API client and the persistence layer.
   *
   * @param client         client for the JSONPlaceholder API (note that we use the interface)
   * @param userRepository repository for cached users
   * @param postRepository repository for cached posts
   */
  public CachingUserService(JsonPlaceholderClient client,
      UserRepository userRepository, PostRepository postRepository) {
    this.client = client;
    this.userRepository = userRepository;
    this.postRepository = postRepository;
  }

  /**
   * Get users from the database, triggering a sync from the external API if the user cache is empty.
   */
  @Override
  @Transactional
  public List<User> getUsers() {
    if (userRepository.count() == 0) {
      syncFromApi();
    }
    return userRepository.findAll();
  }

  /**
   * Get posts for a user from the database, triggering a sync from the external API if the post cache is empty.
   */
  @Override
  @Transactional
  public List<Post> getPostsForUser(Long userId) {
    if (postRepository.count() == 0) {
      syncFromApi();
    }
    return postRepository.findByUserIdOrderByIdAsc(userId);
  }

  /**
   * Deletes all rows from the database and re-fetches everything from the API in a
   * single transaction, so readers never observe a half-empty cache.
   */
  @Override
  @Transactional
  public void refresh() {
    postRepository.deleteAllInBatch();
    userRepository.deleteAllInBatch();
    syncFromApi();
  }

  /**
   * Fetches all users and posts from the external API and persists them.
   */
  private void syncFromApi() {
    List<User> users = client.fetchUsers().stream()
        .map(CachingUserService::toEntity)
        .toList();
    List<Post> posts = client.fetchPosts().stream()
        .map(CachingUserService::toEntity)
        .toList();
    userRepository.saveAll(users);
    postRepository.saveAll(posts);
  }

  /**
   * Maps an API user DTO to its persistent entity.
   *
   * @param dto user model as returned by the external API
   * @return entity ready to be persisted to our db model
   */
  private static User toEntity(UserDto dto) {
    String companyName = dto.company() != null ? dto.company().name() : null;
    return new User(dto.id(), dto.name(), dto.username(), dto.email(),
        dto.phone(), dto.website(), companyName);
  }

  /**
   * Maps an API post DTO to its persistent entity.
   *
   * @param dto post model as returned by the external API
   * @return entity ready to be persisted to our db model
   */
  private static Post toEntity(PostDto dto) {
    return new Post(dto.id(), dto.userId(), dto.title(), dto.body());
  }

}
