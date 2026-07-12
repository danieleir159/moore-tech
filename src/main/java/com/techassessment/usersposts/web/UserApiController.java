package com.techassessment.usersposts.web;

import java.util.List;

import com.techassessment.usersposts.domain.Post;
import com.techassessment.usersposts.domain.User;
import com.techassessment.usersposts.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API consumed by the client-side javascript for interactions
 * (loading a user's posts, refreshing the (cached) data).
 */
@RestController
@RequestMapping("/api")
public class UserApiController {

  private final UserService userService;

  /**
   * @param userService source of user and post data
   */
  public UserApiController(UserService userService) {
    this.userService = userService;
  }

  /**
   * Lists all users.
   *
   * @return every known user as JSON
   */
  @GetMapping("/users")
  public List<User> users() {
    return userService.getUsers();
  }

  /**
   * Lists the posts by a user.
   *
   * @param id identifier of the user
   * @return the user's posts as JSON. empty array if none exist
   */
  @GetMapping("/users/{id}/posts")
  public List<Post> postsForUser(@PathVariable Long id) {
    return userService.getPostsForUser(id);
  }

  /**
   * Clears the local cache, fetches fresh data from the external API and returns the
   * fresh user list.
   *
   * @return the newly synced users as JSON
   */
  @PostMapping("/refresh")
  public List<User> refresh() {
    userService.refresh();
    return userService.getUsers();
  }

}
