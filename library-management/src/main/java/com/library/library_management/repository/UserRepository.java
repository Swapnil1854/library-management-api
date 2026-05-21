package com.library.library_management.repository;

import com.library.library_management.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Used during login — find user by email
    Optional<User> findByEmail(String email);

    // Used during registration — check if email already taken
    boolean existsByEmail(String email);
}