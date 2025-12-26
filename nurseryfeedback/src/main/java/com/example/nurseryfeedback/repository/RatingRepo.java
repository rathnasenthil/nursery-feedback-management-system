package com.example.nurseryfeedback.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.nurseryfeedback.model.Rating;

@Repository
public interface RatingRepo extends JpaRepository<Rating, Long> {
    
}
