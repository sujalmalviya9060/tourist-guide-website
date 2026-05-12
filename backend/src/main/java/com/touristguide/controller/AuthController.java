package com.touristguide.controller;

import com.touristguide.model.User;
import com.touristguide.service.AuthService;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(
            @RequestParam String username,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            @RequestParam String firstName,
            @RequestParam String lastName) {

        Map<String, Object> response = new HashMap<>();

        if (!password.equals(confirmPassword)) {

            response.put("success", false);
            response.put("message", "Passwords do not match");

            return ResponseEntity.badRequest().body(response);
        }

        if (!authService.validateEmail(email)) {

            response.put("success", false);
            response.put("message", "Invalid email format");

            return ResponseEntity.badRequest().body(response);
        }

        if (!authService.isUsernameAvailable(username)) {

            response.put("success", false);
            response.put("message", "Username already exists");

            return ResponseEntity.badRequest().body(response);
        }

        if (!authService.isEmailAvailable(email)) {

            response.put("success", false);
            response.put("message", "Email already registered");

            return ResponseEntity.badRequest().body(response);
        }

        boolean success = authService.registerUser(
                username,
                email,
                password,
                firstName,
                lastName
        );

        if (success) {

            response.put("success", true);
            response.put("message", "Registration successful");

            return ResponseEntity.ok(response);
        }

        response.put("success", false);
        response.put("message", "Registration failed");

        return ResponseEntity.internalServerError().body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session) {

        Map<String, Object> response = new HashMap<>();

        User user = authService.loginUser(username, password);

        if (user == null) {

            response.put("success", false);
            response.put("message", "Invalid username or password");

            return ResponseEntity.badRequest().body(response);
        }

        session.setAttribute("userId", user.getUserId());
        session.setAttribute("username", user.getUsername());
        session.setAttribute("email", user.getEmail());
        session.setAttribute("firstName", user.getFirstName());
        session.setAttribute("isLoggedIn", true);

        response.put("success", true);
        response.put("message", "Login successful");
        response.put("user", user);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpSession session) {

        session.invalidate();

        Map<String, Object> response = new HashMap<>();

        response.put("success", true);
        response.put("message", "Logout successful");

        return ResponseEntity.ok(response);
    }

    @GetMapping("/profile")
    public ResponseEntity<?> showProfile(HttpSession session) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return ResponseEntity.status(401).body("User not logged in");
        }

        User user = authService.getUserById(userId);

        return ResponseEntity.ok(user);
    }

    @PostMapping("/updateProfile")
    public ResponseEntity<?> updateProfile(
            @RequestParam String firstName,
            @RequestParam String lastName,
            @RequestParam String phone,
            HttpSession session) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return ResponseEntity.status(401).body("User not logged in");
        }

        boolean success = authService.updateUserProfile(
                userId,
                firstName,
                lastName,
                phone
        );

        Map<String, Object> response = new HashMap<>();

        if (success) {

            session.setAttribute("firstName", firstName);

            response.put("success", true);
            response.put("message", "Profile updated successfully");

            return ResponseEntity.ok(response);
        }

        response.put("success", false);
        response.put("message", "Profile update failed");

        return ResponseEntity.badRequest().body(response);
    }
}