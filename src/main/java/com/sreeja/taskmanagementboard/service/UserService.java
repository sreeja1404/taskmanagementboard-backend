package com.sreeja.taskmanagementboard.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sreeja.taskmanagementboard.entity.User;
import com.sreeja.taskmanagementboard.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Register User
    public User register(User user) {

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return null;
        }

        return userRepository.save(user);

    }

    // Login User
    public User login(String email, String password) {

        Optional<User> user = userRepository.findByEmail(email);

        if (user.isPresent() &&
            user.get().getPassword().equals(password)) {

            return user.get();
        }

        return null;
    }

}