package com.example.demo.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.CognitiveExercise;
import com.example.demo.service.ExerciseService;


@RestController
@RequestMapping("/api/exercises")
@CrossOrigin(origins = "*")
public class ExerciseController {

    private final ExerciseService service;

    public ExerciseController(ExerciseService service) {
        this.service = service;
    }

    // GET ALL EXERCISES
    @GetMapping
    public ResponseEntity<Page<CognitiveExercise>> getAllExercises(Pageable pageable) {
        return ResponseEntity.ok(service.getAllExercises(pageable));
    }

    // CREATE EXERCISE
    @PostMapping
    @PreAuthorize("hasRole('SYSTEM_ARCHITECT')")
    public ResponseEntity<CognitiveExercise> createExercise(@RequestBody CognitiveExercise exercise) {
        return ResponseEntity.ok(service.createExercise(exercise));
    }

    // GET EXERCISE BY ID
    @GetMapping("/{id}")
    public ResponseEntity<CognitiveExercise> getExerciseById(@PathVariable Long id) {

        CognitiveExercise exercise = service.getExerciseById(id);

        if (exercise == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(exercise);
    }

    // UPDATE EXERCISE
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('SYSTEM_ARCHITECT')")
    public ResponseEntity<CognitiveExercise> updateExercise(
            @PathVariable Long id,
            @RequestBody CognitiveExercise exercise) {

        CognitiveExercise updatedExercise = service.updateExercise(id, exercise);

        if (updatedExercise == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedExercise);
    }

    // DELETE EXERCISE
    @DeleteMapping("/{id}")
    @Transactional
    @PreAuthorize("hasRole('SYSTEM_ARCHITECT')")
    public ResponseEntity<Void> deleteExercise(@PathVariable Long id) {

        service.deleteExercise(id);

        return ResponseEntity.ok().build();
    }
}
