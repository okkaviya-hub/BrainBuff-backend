package com.example.demo.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.ProgramRequestDto;
import com.example.demo.entity.TrainingProgram;
import com.example.demo.service.ProgramCuratorService;

@RestController
@RequestMapping("/api/programs")
@CrossOrigin(origins = "*")
public class ProgramController {

    private final ProgramCuratorService service;

    public ProgramController(ProgramCuratorService service) {
        this.service = service;
    }

    // GET ALL PROGRAMS
    @GetMapping
    public ResponseEntity<Page<TrainingProgram>> getAllPrograms(Pageable pageable) {
        return ResponseEntity.ok(service.getAllPrograms(pageable));
    }

    // CREATE PROGRAM
    @PostMapping
    @PreAuthorize("hasAnyRole('SYSTEM_ARCHITECT','NEURO_COACH')")
    public ResponseEntity<Void> createProgram(@RequestBody ProgramRequestDto request) {

        service.createProgram(request);

        return ResponseEntity.ok().build();
    }

    // GET PROGRAM BY ID
    @GetMapping("/{id}")
    public ResponseEntity<TrainingProgram> getProgramById(@PathVariable Long id) {

        TrainingProgram program = service.getProgramById(id);

        if (program == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(program);
    }

    // UPDATE PROGRAM
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SYSTEM_ARCHITECT','NEURO_COACH')")
    public ResponseEntity<Void> updateProgram(
            @PathVariable Long id,
            @RequestBody ProgramRequestDto request) {

        service.updateProgram(id, request);

        return ResponseEntity.ok().build();
    }

    // DELETE PROGRAM
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SYSTEM_ARCHITECT','NEURO_COACH')")
    public ResponseEntity<String> deleteProgram(@PathVariable Long id) {

        service.deleteProgram(id);

        return ResponseEntity.ok("Program deleted successfully.");
    }
}