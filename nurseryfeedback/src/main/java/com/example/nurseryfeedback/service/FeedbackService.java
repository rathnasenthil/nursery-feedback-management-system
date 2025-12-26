package com.example.nurseryfeedback.service;

import java.util.List;

import com.example.nurseryfeedback.model.Feedback;

public interface FeedbackService {
    Feedback saveFeedback(Feedback feedback);
    List<Feedback> getAll();
    Feedback getFeedbackById(long feedbackId);
}
