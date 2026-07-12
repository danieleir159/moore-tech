package com.techassessment.usersposts.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * JPA entity representing a user from the JSONPlaceholder API after being fetched and persisted in our db
 *
 * The primary key is the identifier assigned by the external API (not
 * generated locally).
 */
@Entity
@Table(name = "users")
public class User {

  @Id
  private Long id;

  private String name;
  private String username;
  private String email;
  private String phone;
  private String website;
  private String companyName;

  /** Required by JPA; not for application use. */
  protected User() {
  }

  /**
   * Creates a fully populated user.
   *
   * @param id          identifier of user
   * @param name        full display name
   * @param username    unique handle
   * @param email       email address
   * @param phone       phone number
   * @param website     website
   * @param companyName name of the company the user works for
   */
  public User(Long id, String name, String username, String email,
      String phone, String website, String companyName) {
    this.id = id;
    this.name = name;
    this.username = username;
    this.email = email;
    this.phone = phone;
    this.website = website;
    this.companyName = companyName;
  }

  /** @return the identifier of the user */
  public Long getId() {
    return id;
  }

  /** @return the full display name */
  public String getName() {
    return name;
  }

  /** @return the unique handle */
  public String getUsername() {
    return username;
  }

  /** @return the contact email address */
  public String getEmail() {
    return email;
  }

  /** @return the contact phone number */
  public String getPhone() {
    return phone;
  }

  /** @return the personal or company website */
  public String getWebsite() {
    return website;
  }

  /** @return the name of the company the user works for */
  public String getCompanyName() {
    return companyName;
  }

}
