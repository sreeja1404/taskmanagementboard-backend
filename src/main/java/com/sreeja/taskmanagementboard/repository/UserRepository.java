package com.sreeja.taskmanagementboard.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sreeja.taskmanagementboard.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

}