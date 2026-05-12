package com.touristguide.controller;

import com.touristguide.model.Attraction;
import com.touristguide.model.Hotel;
import com.touristguide.model.Review;
import com.touristguide.model.User;
import com.touristguide.service.AttractionService;
import com.touristguide.service.AuthService;
import com.touristguide.service.HotelService;
import com.touristguide.service.ReviewService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @Autowired
    private AttractionService attractionService;

    @Autowired
    private HotelService hotelService;

    @Autowired
    private AuthService authService;

    @GetMapping("/attraction/{attractionId}")
    public ResponseEntity<?> getAttractionReviews(
            @PathVariable Integer attractionId) {

        Attraction attraction =
                attractionService.getAttractionById(attractionId);

        if (attraction == null) {
            return ResponseEntity.notFound().build();
        }

        List<Review> reviews =
                reviewService.getReviewsByAttraction(attraction);

        Double avgRating =
                reviewService.getAverageRatingForAttraction(attraction);

        Map<String, Object> response =
                new HashMap<>();

        response.put("attraction", attraction);
        response.put("reviews", reviews);
        response.put("avgRating", avgRating);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/hotel/{hotelId}")
    public ResponseEntity<?> getHotelReviews(
            @PathVariable Integer hotelId) {

        Hotel hotel =
                hotelService.getHotelById(hotelId);

        if (hotel == null) {
            return ResponseEntity.notFound().build();
        }

        List<Review> reviews =
                reviewService.getReviewsByHotel(hotel);

        Double avgRating =
                reviewService.getAverageRatingForHotel(hotel);

        Map<String, Object> response =
                new HashMap<>();

        response.put("hotel", hotel);
        response.put("reviews", reviews);
        response.put("avgRating", avgRating);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/attraction/{attractionId}/add")
    public ResponseEntity<?> addAttractionReview(
            @PathVariable Integer attractionId,
            @RequestParam Integer rating,
            @RequestParam String title,
            @RequestParam String reviewText,
            HttpSession session) {

        Integer userId =
                (Integer) session.getAttribute("userId");

        if (userId == null) {

            return ResponseEntity
                    .status(401)
                    .body("User not logged in");
        }

        Attraction attraction =
                attractionService.getAttractionById(attractionId);

        if (attraction == null) {
            return ResponseEntity.notFound().build();
        }

        User user =
                authService.getUserById(userId);

        Review review =
                new Review(user, rating, title, reviewText);

        review.setAttraction(attraction);

        reviewService.saveReview(review);

        Map<String, Object> response =
                new HashMap<>();

        response.put("success", true);
        response.put("message", "Review added successfully");

        return ResponseEntity.ok(response);
    }

    @PostMapping("/hotel/{hotelId}/add")
    public ResponseEntity<?> addHotelReview(
            @PathVariable Integer hotelId,
            @RequestParam Integer rating,
            @RequestParam String title,
            @RequestParam String reviewText,
            HttpSession session) {

        Integer userId =
                (Integer) session.getAttribute("userId");

        if (userId == null) {

            return ResponseEntity
                    .status(401)
                    .body("User not logged in");
        }

        Hotel hotel =
                hotelService.getHotelById(hotelId);

        if (hotel == null) {
            return ResponseEntity.notFound().build();
        }

        User user =
                authService.getUserById(userId);

        Review review =
                new Review(user, rating, title, reviewText);

        review.setHotel(hotel);

        reviewService.saveReview(review);

        Map<String, Object> response =
                new HashMap<>();

        response.put("success", true);
        response.put("message", "Review added successfully");

        return ResponseEntity.ok(response);
    }
}