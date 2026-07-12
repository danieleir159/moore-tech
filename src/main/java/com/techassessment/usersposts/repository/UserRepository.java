package com.techassessment.usersposts.repository;

import com.techassessment.usersposts.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for user entities.
 *
 * All standard CRUD operations are inherited from the default
 * JpaRepository; no custom queries are required for users.
 */
public interface UserRepository extends JpaRepository<User, Long> {
}
