package com.techassessment.usersposts.client;

import java.util.List;

import com.techassessment.usersposts.client.dto.PostDto;
import com.techassessment.usersposts.client.dto.UserDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/**
 * An implementation of JsonPlaceholderClient backed by Spring's
 * RestClient.
 *
 * The API base URL is accessed through the jsonplaceholder.base-url property under application.yml.
 */
@Component
public class RestClientJsonPlaceholderClient implements JsonPlaceholderClient {

  private final RestClient restClient;

  /**
   * Builds the underlying HTTP client.
   *
   * @param builder Spring Boot's RestClient.Builder
   * @param baseUrl base URL of the JSONPlaceholder API
   */
  public RestClientJsonPlaceholderClient(
      RestClient.Builder builder,
      @Value("${jsonplaceholder.base-url}") String baseUrl) {
    this.restClient = builder.baseUrl(baseUrl).build();
  }

  /** 
   * Fetch users from the JSONPlaceholder API. No pagination is used for simplicity
   */
  @Override
  public List<UserDto> fetchUsers() {
    return restClient.get()
        .uri("/users")
        .retrieve()
        .body(new ParameterizedTypeReference<List<UserDto>>() {
        });
  }

  /** 
   * Fetch posts from the JSONPlaceholder API.
   * No pagination is used for simplicity.
   */
  @Override
  public List<PostDto> fetchPosts() {
    return restClient.get()
        .uri("/posts")
        .retrieve()
        .body(new ParameterizedTypeReference<List<PostDto>>() {
        });
  }

}
