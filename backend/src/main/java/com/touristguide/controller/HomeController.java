package com.touristguide.controller;

import com.touristguide.model.Feedback;
import com.touristguide.model.User;
import com.touristguide.service.AuthService;
import com.touristguide.service.DestinationService;
import com.touristguide.service.FeedbackService;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class HomeController {

    @Autowired
    private DestinationService destinationService;

    @Autowired
    private AuthService authService;

    @Autowired
    private FeedbackService feedbackService;

    @GetMapping("/")
    public ResponseEntity<?> home() {

        return ResponseEntity.ok(
                destinationService.getAllDestinations()
        );
    }

    @GetMapping("/about")
    public ResponseEntity<?> about() {

        Map<String, String> response = new HashMap<>();

        response.put("message", "About page API");

        return ResponseEntity.ok(response);
    }

    @GetMapping("/contact")
    public ResponseEntity<?> contact() {

        Map<String, String> response = new HashMap<>();

        response.put("message", "Contact page API");

        return ResponseEntity.ok(response);
    }

    @PostMapping("/contact/send")
    public ResponseEntity<?> sendContact(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String message,
            HttpSession session) {

        Integer userId =
                (Integer) session.getAttribute("userId");

        if (userId == null) {

            return ResponseEntity
                    .status(401)
                    .body("User not logged in");
        }

        User user =
                authService.getUserById(userId);

        Feedback feedback =
                new Feedback(user, email, message);

        feedback.setFeedbackType("CONTACT");

        feedbackService.saveFeedback(feedback);

        Map<String, Object> response =
                new HashMap<>();

        response.put("success", true);
        response.put(
                "message",
                "Thank you for contacting us! We will get back to you soon."
        );

        return ResponseEntity.ok(response);
    }
}