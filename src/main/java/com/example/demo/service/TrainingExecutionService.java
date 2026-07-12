package com.example.demo.service;

import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.dto.SessionHistoryDto;
import com.example.demo.dto.SessionResultRequestDto;
import com.example.demo.entity.ActivitySession;
import com.example.demo.repository.ActivitySessionRepository;
import com.example.demo.repository.CognitiveExerciseRepository;

@Service
public class TrainingExecutionService {

    private final ActivitySessionRepository repository;
    private final CognitiveExerciseRepository exerciseRepository;

    public TrainingExecutionService(ActivitySessionRepository repository,
                                    CognitiveExerciseRepository exerciseRepository) {
        this.repository = repository;
        this.exerciseRepository = exerciseRepository;
    }

    // Submit Session Result
    public void submitSessionResult(SessionResultRequestDto request) {

        ActivitySession session = new ActivitySession();

        session.setTraineeId(request.getTraineeId());
        session.setExerciseId(request.getExerciseId());
        session.setRawScore(request.getRawScore());
        session.setCompletionTimeMs(request.getCompletionTimeMs());
        session.setAccuracyRate(request.getAccuracyRate());
        session.setStatus("COMPLETED");
        session.setTimestamp(LocalDateTime.now());

        repository.save(session);
    }

    // Get Session History
    public Page<SessionHistoryDto> getHistory(Pageable pageable) {

        return repository.findAll(pageable).map(session -> {

            SessionHistoryDto dto = new SessionHistoryDto();

            dto.setId(session.getId());
            dto.setExerciseId(session.getExerciseId());
            dto.setRawScore(session.getRawScore());
            dto.setAccuracyRate(session.getAccuracyRate());
            dto.setTimestamp(session.getTimestamp());

            String title = exerciseRepository.findById(session.getExerciseId())
                    .map(exercise -> exercise.getTitle())
                    .orElse("Unknown Exercise");

            dto.setExerciseName(title);

            return dto;
        });
    }
}