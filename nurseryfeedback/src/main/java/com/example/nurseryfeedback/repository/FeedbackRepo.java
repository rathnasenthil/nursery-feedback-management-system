package com.example.nurseryfeedback.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.nurseryfeedback.model.Feedback;

@Repository
public interface FeedbackRepo extends JpaRepository<Feedback, Long>{
    
}
