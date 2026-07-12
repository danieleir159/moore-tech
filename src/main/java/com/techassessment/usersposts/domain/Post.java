package com.techassessment.usersposts.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * JPA entity representing a post by the JSONPlaceholder API after being fetched and persisted in our db
 *
 * A post belongs to exactly one User, referenced by getUserId().
 * The primary key is the identifier assigned by the external API.
 */
@Entity
@Table(name = "posts")
public class Post {

  @Id
  private Long id;

  @Column(name = "user_id", nullable = false)
  private Long userId;

  @Column(length = 500)
  private String title;

  @Column(length = 2000)
  private String body;

  /** Required by JPA; not for application use. */
  protected Post() {
  }

  /**
   * Creates a fully populated post.
   *
   * @param id     identifier of the post
   * @param userId identifier of the user who authored the post
   * @param title  post title
   * @param body   post body text
   */
  public Post(Long id, Long userId, String title, String body) {
    this.id = id;
    this.userId = userId;
    this.title = title;
    this.body = body;
  }

  /** @return the identifier assigned by the external API */
  public Long getId() {
    return id;
  }

  /** @return the identifier of the author user */
  public Long getUserId() {
    return userId;
  }

  /** @return the post title */
  public String getTitle() {
    return title;
  }

  /** @return the post body text */
  public String getBody() {
    return body;
  }

}
