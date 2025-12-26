package com.example.nurseryfeedback.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.nurseryfeedback.model.User;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {
     public List<User> findUserByRole(String role);
    public List<User> findByUsernameAndRole(String username,String role);
}
