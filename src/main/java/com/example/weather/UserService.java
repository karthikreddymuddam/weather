package com.example.weather;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    private static final Map<String, User> registeredUsers = new HashMap<>();

    public void registerUser(User user) {
        registeredUsers.put(user.getUsername(), user);
        System.out.println("User registered: " + user.getUsername());
    }

    public User validateCredentials(String username, String password) {
        User user = registeredUsers.get(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public User findByUsername(String username) {
        return registeredUsers.get(username);
    }

    public void updatePassword(String username, String newPassword) {
        User user = registeredUsers.get(username);
        if (user != null) {
            user.setPassword(newPassword);
        }
    }
}
