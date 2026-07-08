package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.CognitiveExercise;

public interface CognitiveExerciseRepository extends JpaRepository<CognitiveExercise, Long> {

}