package com.sms.controller;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sms.model.User;
import com.sms.repository.UserRepository;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    // ==========================
    // REGISTER USER (ADMIN / EMPLOYEE)
    // ==========================
    @PostMapping("/register")
    public Map<String, String> register(@RequestBody User user) {

        Map<String, String> response = new HashMap<>();

        Optional<User> existingUser = userRepository.findByEmail(user.getEmail());

        if (existingUser.isPresent()) {
            response.put("message", "Email already exists");
            return response;
        }

        userRepository.save(user);

        response.put("message", "User registered successfully");

        return response;
    }

    // ==========================
    // LOGIN USER
    // ==========================
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody User loginUser) {

        Map<String, String> response = new HashMap<>();

        Optional<User> userOptional = userRepository.findByEmail(loginUser.getEmail());

        if (userOptional.isEmpty()) {
            response.put("message", "User not found");
            return response;
        }

        User user = userOptional.get();

        if (!user.getPassword().equals(loginUser.getPassword())) {
            response.put("message", "Invalid password");
            return response;
        }

        response.put("message", "Login successful");
        response.put("role", user.getRole());

        return response;
    }
}