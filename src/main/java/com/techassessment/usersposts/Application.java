package com.techassessment.usersposts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point of the web application.
 */
@SpringBootApplication
public class Application {

  /**
   * Starts the web server and the Spring application context.
   * 
   * @param args command line arguments
   */
  public static void main(String[] args) {
    SpringApplication.run(Application.class, args);
  }

}
