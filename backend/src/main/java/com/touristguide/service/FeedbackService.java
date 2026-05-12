package com.touristguide.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.touristguide.dao.FeedbackDAO;
import com.touristguide.model.Feedback;
import com.touristguide.model.User;

@Service
@Transactional
public class FeedbackService {

    @Autowired
    private FeedbackDAO feedbackDAO;

    public List<Feedback> getAllFeedback() {
        return feedbackDAO.findAll();
    }

    public Feedback getFeedbackById(Integer feedbackId) {
        return feedbackDAO.findById(feedbackId);
    }

    public List<Feedback> getFeedbackByUser(User user) {
        return feedbackDAO.findByUser(user);
    }

    public List<Feedback> getPendingFeedback() {
        return feedbackDAO.findByStatus("PENDING");
    }

    public void saveFeedback(Feedback feedback) {
        feedbackDAO.save(feedback);
    }

    public void updateFeedback(Feedback feedback) {
        feedbackDAO.update(feedback);
    }

    public void deleteFeedback(Integer feedbackId) {
        Feedback feedback = feedbackDAO.findById(feedbackId);

        if (feedback != null) {
            feedbackDAO.delete(feedback);
        }
    }

    public void markFeedbackAsResolved(Integer feedbackId) {
        Feedback feedback = feedbackDAO.findById(feedbackId);

        if (feedback != null) {
            feedback.setStatus("RESOLVED");
            feedbackDAO.update(feedback);
        }
    }
}