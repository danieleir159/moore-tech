package com.techassessment.usersposts.web;

import java.util.List;

import com.techassessment.usersposts.domain.Post;
import com.techassessment.usersposts.domain.User;
import com.techassessment.usersposts.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Tests for userapicontroller.
 */
@WebMvcTest(UserApiController.class)
class UserApiControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @MockitoBean
  private UserService userService;

  /** GET /api/users must return the users as a JSON array. */
  @Test
  void usersEndpointReturnsUsersAsJson() throws Exception {
    when(userService.getUsers()).thenReturn(List.of(
        new User(1L, "Leanne", "Bret", "leanne@example.com", "123", "site.org", "Acme")));

    mockMvc.perform(get("/api/users"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].id").value(1))
        .andExpect(jsonPath("$[0].name").value("Leanne"));
  }

  /** GET /api/users/{id}/posts must return that user's posts. */
  @Test
  void postsEndpointReturnsPostsForUser() throws Exception {
    when(userService.getPostsForUser(1L)).thenReturn(List.of(
        new Post(10L, 1L, "a title", "a body")));

    mockMvc.perform(get("/api/users/1/posts"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].id").value(10))
        .andExpect(jsonPath("$[0].title").value("a title"));
  }

}
