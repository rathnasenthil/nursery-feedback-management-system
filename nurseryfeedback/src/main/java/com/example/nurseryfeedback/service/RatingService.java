package com.example.nurseryfeedback.service;

import java.util.List;

import com.example.nurseryfeedback.model.Rating;

public interface RatingService {
    Rating saveRating(Rating rating);
    List<Rating> getAll();
    Rating findByRatingId(long ratingId);
    
}
