package com.miniproject.Blogging_Platform.Repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.miniproject.Blogging_Platform.Model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}