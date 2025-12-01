package com.example.service;

import com.example.model.User;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * UserService - Business logic for user operations
 * This service is part of child-1 module and can be used by other modules
 */
public class UserService {
    private final List<User> users = new ArrayList<>();
    private Long nextId = 1L;

    public UserService() {
        // Initialize with some sample users
        createUser("John Doe", "john.doe@example.com");
        createUser("Jane Smith", "jane.smith@example.com");
    }

    /**
     * Create a new user
     */
    public User createUser(String name, String email) {
        User user = new User(nextId++, name, email);
        users.add(user);
        return user;
    }

    /**
     * Find a user by ID
     */
    public Optional<User> findUserById(Long id) {
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }

    /**
     * Get all users
     */
    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

    /**
     * Find a user by email
     */
    public Optional<User> findUserByEmail(String email) {
        return users.stream()
                .filter(user -> user.getEmail().equals(email))
                .findFirst();
    }

    /**
     * Delete a user by ID
     */
    public boolean deleteUser(Long id) {
        return users.removeIf(user -> user.getId().equals(id));
    }
}

