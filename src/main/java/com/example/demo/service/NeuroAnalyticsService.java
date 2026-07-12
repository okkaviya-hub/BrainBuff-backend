package com.example.demo.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.example.demo.entity.NeuroMetric;
import com.example.demo.repository.NeuroMetricRepository;

@Service
public class NeuroAnalyticsService {

    private final NeuroMetricRepository repository;

    public NeuroAnalyticsService(NeuroMetricRepository repository) {
        this.repository = repository;
    }

    // Update Trainee Metrics
    public void updateTraineeMetrics(Long traineeId) {

        NeuroMetric metric = repository.findByTraineeId(traineeId).orElse(null);

        if (metric != null) {
            metric.setLastUpdated(LocalDateTime.now());
            repository.save(metric);
        }
    }

    // Get Trainee Metrics
    public NeuroMetric getMetrics(Long traineeId) {

        return repository.findByTraineeId(traineeId).orElse(null);

    }

}