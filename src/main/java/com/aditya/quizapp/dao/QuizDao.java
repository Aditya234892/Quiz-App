package com.aditya.quizapp.dao;

import org.springframework.stereotype.Repository;

import com.aditya.quizapp.model.Quiz;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface QuizDao extends JpaRepository<Quiz, Integer>{
    
}
