package com.fitnessApp.userservice.repository;

import com.fitnessApp.userservice.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    boolean existsByEmail(String email);

    boolean existsById(String userId);

    User findByEmail(String email);

    Boolean existsByKeycloakId(String userId);
}
