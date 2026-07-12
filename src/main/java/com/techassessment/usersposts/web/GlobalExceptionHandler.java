package com.techassessment.usersposts.web;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.RestClientException;

/**
 * Translates failures of the external JSONPlaceholder API into a
 * user-friendly 502 error JSON response instead of leaking a
 * stack trace to the client.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

  private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

  /**
   * Handles connectivity or errors raised while calling the
   * external API.
   *
   * @param ex the failure raised by the HTTP client
   * @return a 502 response with a human-readable error message
   */
  @ExceptionHandler(RestClientException.class)
  public ResponseEntity<Map<String, String>> handleExternalApiFailure(RestClientException ex) {
    log.error("Call to JSONPlaceholder failed", ex);
    return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
        .body(Map.of("error", "The external data source is currently unavailable. Please try again later."));
  }

}
