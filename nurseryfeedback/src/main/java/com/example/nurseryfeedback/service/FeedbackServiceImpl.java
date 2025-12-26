package com.example.nurseryfeedback.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.nurseryfeedback.model.Feedback;
import com.example.nurseryfeedback.repository.FeedbackRepo;

@Service
public class FeedbackServiceImpl implements FeedbackService {
    @Autowired
    FeedbackRepo feedbackRepo;

    @Override
    public Feedback saveFeedback(Feedback feedback) {
        return feedbackRepo.save(feedback);
    }

    @Override
    public List<Feedback> getAll() {
        return feedbackRepo.findAll();
    }

    @Override
    public Feedback getFeedbackById(long feedbackId) {
        return feedbackRepo.findById(feedbackId).orElse(null);
    }
    
        
    
}
