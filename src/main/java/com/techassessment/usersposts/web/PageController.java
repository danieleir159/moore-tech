package com.techassessment.usersposts.web;

import com.techassessment.usersposts.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Serves the server-side rendered (SSR) pages of the application.
 *
 * Only the initial page load is rendered on the server. Subsequent
 * interactions are handled client-side against UserApiController
 */
@Controller
public class PageController {

  private final UserService userService;

  /**
   * @param userService source of user data for the rendered pages
   */
  public PageController(UserService userService) {
    this.userService = userService;
  }

  /**
   * Renders the home page listing all users.
   *
   * @param model view model populated with the user attribute
   * @return the users Thymeleaf template
   */
  @GetMapping("/")
  public String users(Model model) {
    model.addAttribute("users", userService.getUsers());
    return "users";
  }

}
