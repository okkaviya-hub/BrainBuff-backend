package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.NeuroMetric;
import com.example.demo.service.NeuroAnalyticsService;

@RestController
@RequestMapping("/api/analytics")
@CrossOrigin(origins = "*")
public class AnalyticsController {

    private final NeuroAnalyticsService service;

    public AnalyticsController(NeuroAnalyticsService service) {
        this.service = service;
    }

    // Get Trainee Metrics
    @GetMapping("/metrics/{traineeId}")
    @PreAuthorize("hasAnyRole('TRAINEE','NEURO_COACH','SYSTEM_ARCHITECT')")
    public ResponseEntity<NeuroMetric> getMetrics(@PathVariable Long traineeId) {

        NeuroMetric metric = service.getMetrics(traineeId);

        if (metric == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(metric);
    }

}