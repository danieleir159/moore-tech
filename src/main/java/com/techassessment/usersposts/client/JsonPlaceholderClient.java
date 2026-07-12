package com.techassessment.usersposts.client;

import java.util.List;

import com.techassessment.usersposts.client.dto.PostDto;
import com.techassessment.usersposts.client.dto.UserDto;

/**
 * Abstraction for the external JSONPlaceholder API.
 *
 * Consumers depend on this interface rather than a concrete HTTP client for dependency inversion.
 * This keeps the transport implementation swappable and makes the service layer easy to unit test.
 */
public interface JsonPlaceholderClient {

  /**
   * Fetches all users from the external API.
   *
   * @return the users as returned by the /users endpoint
   * @throws org.springframework.web.client.RestClientException if the API
   *         is unreachable or responds with an error
   */
  List<UserDto> fetchUsers();

  /**
   * Fetches all posts from the external API.
   *
   * @return the posts as returned by the /posts endpoint
   * @throws org.springframework.web.client.RestClientException if the API
   *         is unreachable or responds with an error
   */
  List<PostDto> fetchPosts();

}
