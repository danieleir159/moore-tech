package com.techassessment.usersposts.client.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Data transfer object mirroring the JSON shape of a post returned by the
 * JSONPlaceholder /posts endpoint
 *
 * @param id     identifier assigned by the API
 * @param userId identifier of the user
 * @param title  post title
 * @param body   post body text
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record PostDto(
    Long id,
    Long userId,
    String title,
    String body) {
}
