package com.example.nurseryfeedback.repository;

//import java.util.Locale.Category;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.nurseryfeedback.model.Category;

@Repository
public interface CategoryRepo extends JpaRepository<Category, Long>{
    
}
