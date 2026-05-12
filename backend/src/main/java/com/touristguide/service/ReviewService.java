package com.touristguide.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.touristguide.dao.ReviewDAO;
import com.touristguide.model.Attraction;
import com.touristguide.model.Hotel;
import com.touristguide.model.Review;
import com.touristguide.model.User;

@Service
@Transactional
public class ReviewService {

    @Autowired
    private ReviewDAO reviewDAO;

    public List<Review> getAllReviews() {
        return reviewDAO.findAll();
    }

    public Review getReviewById(Integer reviewId) {
        return reviewDAO.findById(reviewId);
    }

    public List<Review> getReviewsByAttraction(Attraction attraction) {
        return reviewDAO.findByAttraction(attraction);
    }

    public List<Review> getReviewsByHotel(Hotel hotel) {
        return reviewDAO.findByHotel(hotel);
    }

    public List<Review> getReviewsByUser(User user) {
        return reviewDAO.findByUser(user);
    }

    public Double getAverageRatingForAttraction(Attraction attraction) {
        return reviewDAO.getAverageRatingForAttraction(attraction);
    }

    public Double getAverageRatingForHotel(Hotel hotel) {
        return reviewDAO.getAverageRatingForHotel(hotel);
    }

    public void saveReview(Review review) {
        reviewDAO.save(review);
    }

    public void updateReview(Review review) {
        reviewDAO.update(review);
    }

    public void deleteReview(Integer reviewId) {
        Review review = reviewDAO.findById(reviewId);

        if (review != null) {
            reviewDAO.delete(review);
        }
    }

    public void markReviewAsHelpful(Integer reviewId) {

        Review review = reviewDAO.findById(reviewId);

        if (review != null) {

            Integer helpfulCount = review.getHelpfulCount();

            if (helpfulCount == null) {
                helpfulCount = 0;
            }

            review.setHelpfulCount(helpfulCount + 1);

            reviewDAO.update(review);
        }
    }
}