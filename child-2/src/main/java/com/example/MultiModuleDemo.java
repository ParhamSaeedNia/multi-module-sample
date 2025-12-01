package com.example;

import com.example.controller.UserController;
import com.example.model.User;
import com.example.util.UserPrinter;
import java.util.Optional;

/**
 * Main application class demonstrating multi-module Maven project
 * 
 * This class shows:
 * 1. How child-2 module can use classes from child-1 module
 * 2. How modules work together in a multi-module project
 * 
 * Module Structure:
 * - child-1: Contains domain models (User) and services (UserService)
 * - child-2: Contains controllers and utilities that depend on child-1
 */
public class MultiModuleDemo {
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("Multi-Module Maven Project Demo");
        System.out.println("========================================\n");
        
        // Create a controller from child-2 that uses services from child-1
        UserController controller = new UserController();
        
        // Demonstrate: Get all users (uses UserService from child-1)
        System.out.println("1. Fetching all users from the system:");
        UserPrinter.printUsers(controller.getAllUsers());
        
        // Demonstrate: Get user by ID (uses UserService from child-1)
        System.out.println("2. Fetching user with ID 1:");
        Optional<User> user = controller.getUserById(1L);
        user.ifPresent(UserPrinter::printUser);
        
        // Demonstrate: Create a new user (uses UserService from child-1)
        System.out.println("\n3. Creating a new user:");
        User newUser = controller.createUser("Alice Johnson", "alice.johnson@example.com");
        UserPrinter.printUser(newUser);
        
        // Demonstrate: Get all users again to see the new user
        System.out.println("\n4. Fetching all users again (including the new one):");
        UserPrinter.printUsers(controller.getAllUsers());
        
        // Demonstrate: Find user by ID
        System.out.println("5. Fetching the newly created user (ID: " + newUser.getId() + "):");
        controller.getUserById(newUser.getId())
                .ifPresent(UserPrinter::printUser);
        
        System.out.println("\n========================================");
        System.out.println("Demo completed successfully!");
        System.out.println("========================================");
        System.out.println("\nKey Learning Points:");
        System.out.println("- child-1 module provides: User model and UserService");
        System.out.println("- child-2 module depends on child-1 and uses its classes");
        System.out.println("- Maven handles the dependency resolution automatically");
        System.out.println("- Each module can be built independently or together");
    }
}

