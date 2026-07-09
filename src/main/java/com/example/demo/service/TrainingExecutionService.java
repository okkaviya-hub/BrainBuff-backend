package com.example.demo.service;

import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.dto.SessionResultRequestDto;
import com.example.demo.entity.ActivitySession;
import com.example.demo.repository.ActivitySessionRepository;

@Service
public class TrainingExecutionService {

    private final ActivitySessionRepository repository;

    public TrainingExecutionService(ActivitySessionRepository repository) {
        this.repository = repository;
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
    public Page<ActivitySession> getHistory(Pageable pageable) {

        return repository.findAll(pageable);

    }

}