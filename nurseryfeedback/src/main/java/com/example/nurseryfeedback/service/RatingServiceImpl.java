package com.example.nurseryfeedback.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.nurseryfeedback.model.Rating;
import com.example.nurseryfeedback.repository.RatingRepo;

@Service
public class RatingServiceImpl implements RatingService {
    @Autowired
    RatingRepo ratingRepo;

    @Override
    public Rating saveRating(Rating rating) {
        return ratingRepo.save(rating);
    }

    @Override
    public List<Rating> getAll() {
        return ratingRepo.findAll();
    }

    @Override
    public Rating findByRatingId(long ratingId) {
        return ratingRepo.findById(ratingId).orElse(null);
    }

}
