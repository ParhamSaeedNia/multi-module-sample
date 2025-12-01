package com.example.util;

import com.example.model.User;
import java.util.List;

/**
 * UserPrinter - Utility class for formatting user output
 * This demonstrates another way child-2 can use the User model from child-1
 */
public class UserPrinter {
    
    /**
     * Print a single user
     */
    public static void printUser(User user) {
        if (user != null) {
            System.out.println("┌─────────────────────────────┐");
            System.out.println("│ User ID: " + user.getId());
            System.out.println("│ Name:    " + user.getName());
            System.out.println("│ Email:   " + user.getEmail());
            System.out.println("└─────────────────────────────┘");
        } else {
            System.out.println("User is null");
        }
    }

    /**
     * Print a list of users
     */
    public static void printUsers(List<User> users) {
        System.out.println("\n=== User List ===");
        if (users.isEmpty()) {
            System.out.println("No users found.");
        } else {
            users.forEach(UserPrinter::printUser);
        }
        System.out.println("Total users: " + users.size() + "\n");
    }
}

