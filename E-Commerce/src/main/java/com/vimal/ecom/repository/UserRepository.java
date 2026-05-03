package com.vimal.ecom.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vimal.ecom.enums.UserRole;
import com.vimal.ecom.model.User;

@Repository

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findFirstByEmail(String email);

    // Only Used to check of ADMIN exists (running for first time)
    Optional<User> findByRole(UserRole userRole);

}
