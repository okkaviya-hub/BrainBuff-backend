package com.example.demo.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.SessionHistoryDto;
import com.example.demo.dto.SessionResultRequestDto;
import com.example.demo.service.TrainingExecutionService;

@RestController
@RequestMapping("/api/sessions")
@CrossOrigin(origins = "*")
public class SessionController {

    private final TrainingExecutionService service;

    public SessionController(TrainingExecutionService service) {
        this.service = service;
    }

    // Submit Session Result
    @PostMapping("/submit")
    @PreAuthorize("hasAnyRole('TRAINEE','SYSTEM_ARCHITECT','NEURO_COACH')")
    public ResponseEntity<String> submitResult(@RequestBody SessionResultRequestDto request) {

        System.out.println("Submit Session API Called");

        service.submitSessionResult(request);

        return ResponseEntity.ok("Result submitted successfully.");
    }

    // Session History
    @GetMapping("/history")
    @PreAuthorize("hasAnyRole('TRAINEE','SYSTEM_ARCHITECT','NEURO_COACH')")
    public ResponseEntity<Page<SessionHistoryDto>> getHistory(Pageable pageable) {

        System.out.println("History API Called");

        return ResponseEntity.ok(service.getHistory(pageable));
    }
}