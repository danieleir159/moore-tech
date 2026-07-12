package com.techassessment.usersposts.client.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Data transfer object mirroring the JSON shape of a user returned by the
 * JSONPlaceholder /user endpoint.
 *
 * only the fields the application needs are mapped; unknown
 * properties (e.g. address) are ignored.
 *
 * @param id       user identifier
 * @param name     full name
 * @param username unique handle
 * @param email    email address
 * @param phone    phone number
 * @param website  website
 * @param company  nested company object
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record UserDto(
    Long id,
    String name,
    String username,
    String email,
    String phone,
    String website,
    CompanyDto company) {

  /**
   * Nested company object of a JSONPlaceholder user.
   *
   * @param name company name
   */
  @JsonIgnoreProperties(ignoreUnknown = true)
  public record CompanyDto(String name) {
  }

}
