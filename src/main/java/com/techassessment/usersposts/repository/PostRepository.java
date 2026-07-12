package com.techassessment.usersposts.repository;

import java.util.List;

import com.techassessment.usersposts.domain.Post;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for Post entities.
 */
public interface PostRepository extends JpaRepository<Post, Long> {

  /**
   * Returns all posts authored by the given user, ordered by post id.
   *
   * @param userId identifier of the user
   * @return the user's posts, oldest id first; empty if the user has none
   */
  List<Post> findByUserIdOrderByIdAsc(Long userId);

}
