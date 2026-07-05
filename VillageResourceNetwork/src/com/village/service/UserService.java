package com.village.service;

import com.village.model.User;
import java.util.ArrayList;
import java.util.List;

public class UserService {
    private List<User> users = new ArrayList<>();
    private int idCounter = 1;

    // Register new user
    public User register(String name, String village, String phone, String password) {
        // Phone already exists check
        for (User u : users) {
            if (u.getPhone().equals(phone)) {
                System.out.println("Phone number already registered!");
                return null;
            }
        }
        String userId = "U" + String.format("%03d", idCounter++);
        User newUser = new User(userId, name, village, phone, password);
        users.add(newUser);
        System.out.println("Registration successful! Your ID: " + userId);
        return newUser;
    }

    // Login
    public User login(String phone, String password) {
        for (User u : users) {
            if (u.getPhone().equals(phone) && u.getPassword().equals(password)) {
                System.out.println("Login successful! Welcome, " + u.getName());
                return u;
            }
        }
        System.out.println("Invalid phone or password!");
        return null;
    }

    // Get user by ID
    public User getUserById(String userId) {
        for (User u : users) {
            if (u.getUserId().equals(userId)) return u;
        }
        return null;
    }

    // Get all users
    public List<User> getAllUsers() {
        return users;
    }
}
