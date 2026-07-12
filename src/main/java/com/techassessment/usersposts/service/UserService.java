package com.techassessment.usersposts.service;

import java.util.List;

import com.techassessment.usersposts.domain.Post;
import com.techassessment.usersposts.domain.User;

/**
 * Provides users and their posts, regardless of where the data comes from.
 *
 * Controllers should depend on this interface only; the current implementation (CachingUserService.java)
 * serves data from a database cache, but the
 * contract allows alternative strategies.
 */
public interface UserService {

  /**
   * Returns all known users.
   *
   * @return every user
   */
  List<User> getUsers();

  /**
   * Returns all posts by the given user.
   *
   * @param userId identifier of the user
   * @return the user's posts, empty if the user has none or does not exist
   */
  List<Post> getPostsForUser(Long userId);

  /**
   * Discards any locally held data and re-loads it from the source of truth.
   */
  void refresh();

}
