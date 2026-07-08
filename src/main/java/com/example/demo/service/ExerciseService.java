package com.example.demo.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.entity.CognitiveExercise;
import com.example.demo.repository.CognitiveExerciseRepository;

@Service
public class ExerciseService {

    private final CognitiveExerciseRepository repository;

    public ExerciseService(CognitiveExerciseRepository repository) {
        this.repository = repository;
    }

    public Page<CognitiveExercise> getAllExercises(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public CognitiveExercise createExercise(CognitiveExercise exercise) {
        return repository.save(exercise);
    }

    public CognitiveExercise getExerciseById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public CognitiveExercise updateExercise(Long id, CognitiveExercise exercise) {

        CognitiveExercise existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setTitle(exercise.getTitle());
            existing.setDescription(exercise.getDescription());
            existing.setExerciseType(exercise.getExerciseType());
            existing.setDifficultyLevel(exercise.getDifficultyLevel());
            existing.setInstructions(exercise.getInstructions());

            return repository.save(existing);
        }

        return null;
    }

    public void deleteExercise(Long id) {
        repository.deleteById(id);
    }
}