package com.example.controller;

import com.example.model.User;
import com.example.service.UserService;
import java.util.List;
import java.util.Optional;

/**
 * UserController - API/Controller layer
 * This class is in child-2 module and demonstrates how to use classes from child-1 module
 * 
 * Note: child-2 depends on child-1, so it can import and use:
 * - User model from child-1
 * - UserService from child-1
 */
public class UserController {
    private final UserService userService;

    public UserController() {
        // Use the UserService from child-1 module
        this.userService = new UserService();
    }

    /**
     * Get all users - delegates to UserService from child-1
     */
    public List<User> getAllUsers() {
        System.out.println("UserController: Fetching all users...");
        return userService.getAllUsers();
    }

    /**
     * Get user by ID - delegates to UserService from child-1
     */
    public Optional<User> getUserById(Long id) {
        System.out.println("UserController: Fetching user with ID: " + id);
        return userService.findUserById(id);
    }

    /**
     * Create a new user - delegates to UserService from child-1
     */
    public User createUser(String name, String email) {
        System.out.println("UserController: Creating new user - " + name);
        return userService.createUser(name, email);
    }

    /**
     * Delete a user - delegates to UserService from child-1
     */
    public boolean deleteUser(Long id) {
        System.out.println("UserController: Deleting user with ID: " + id);
        return userService.deleteUser(id);
    }
}

