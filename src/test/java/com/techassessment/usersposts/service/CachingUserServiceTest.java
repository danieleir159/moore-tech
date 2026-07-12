package com.techassessment.usersposts.service;

import java.util.List;

import com.techassessment.usersposts.client.JsonPlaceholderClient;
import com.techassessment.usersposts.client.dto.PostDto;
import com.techassessment.usersposts.client.dto.UserDto;
import com.techassessment.usersposts.domain.Post;
import com.techassessment.usersposts.domain.User;
import com.techassessment.usersposts.repository.PostRepository;
import com.techassessment.usersposts.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.anyList;

/**
 * Unit tests for cacheuserservice
 */
@ExtendWith(MockitoExtension.class)
class CachingUserServiceTest {

  @Mock
  private JsonPlaceholderClient client;

  @Mock
  private UserRepository userRepository;

  @Mock
  private PostRepository postRepository;

  @InjectMocks
  private CachingUserService service;

  /** A populated cache must be served without calling the external API. */
  @Test
  void getUsersServesFromDatabaseWhenPopulated() {
    User user = new User(1L, "Leanne", "Bret", "leanne@example.com", "123", "site.org", "Acme");
    when(userRepository.count()).thenReturn(1L);
    when(userRepository.findAll()).thenReturn(List.of(user));

    List<User> result = service.getUsers();

    assertThat(result).containsExactly(user);
    verify(client, never()).fetchUsers();
  }

  /** An empty cache must trigger a fetch from the API and persist the data. */
  @Test
  void getUsersFetchesAndSavesWhenDatabaseIsEmpty() {
    when(userRepository.count()).thenReturn(0L);
    when(client.fetchUsers()).thenReturn(List.of(
        new UserDto(1L, "Leanne", "Bret", "leanne@example.com", "123", "site.org",
            new UserDto.CompanyDto("Acme"))));
    when(client.fetchPosts()).thenReturn(List.of(
        new PostDto(1L, 1L, "title", "body")));
    when(userRepository.findAll()).thenReturn(List.of());

    service.getUsers();

    verify(userRepository).saveAll(anyList());
    verify(postRepository).saveAll(anyList());
  }

  /** Cached posts must be served without calling the external API. */
  @Test
  void getPostsForUserServesFromDatabaseWhenPopulated() {
    Post post = new Post(1L, 1L, "title", "body");
    when(postRepository.count()).thenReturn(1L);
    when(postRepository.findByUserIdOrderByIdAsc(1L)).thenReturn(List.of(post));

    List<Post> result = service.getPostsForUser(1L);

    assertThat(result).containsExactly(post);
    verify(client, never()).fetchPosts();
  }

}
