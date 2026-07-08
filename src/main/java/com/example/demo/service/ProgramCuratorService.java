package com.example.demo.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ProgramRequestDto;
import com.example.demo.entity.TrainingProgram;
import com.example.demo.repository.TrainingProgramRepository;

@Service
public class ProgramCuratorService {

    private final TrainingProgramRepository repository;

    public ProgramCuratorService(TrainingProgramRepository repository) {
        this.repository = repository;
    }

    // Create Program
    public void createProgram(ProgramRequestDto request) {

        TrainingProgram program = new TrainingProgram();

        program.setName(request.getName());
        program.setTargetFocusArea(request.getTargetFocusArea());
        program.setDurationWeeks(request.getDurationWeeks());

        repository.save(program);
    }

    // Update Program
    public void updateProgram(Long id, ProgramRequestDto request) {

        TrainingProgram program = repository.findById(id).orElse(null);

        if (program != null) {
            program.setName(request.getName());
            program.setTargetFocusArea(request.getTargetFocusArea());
            program.setDurationWeeks(request.getDurationWeeks());

            repository.save(program);
        }
    }

    // Delete Program
    public void deleteProgram(Long id) {
        repository.deleteById(id);
    }
    // Get All Programs
public Page<TrainingProgram> getAllPrograms(Pageable pageable) {
    return repository.findAll(pageable);
}

// Get Program By Id
public TrainingProgram getProgramById(Long id) {
    return repository.findById(id).orElse(null);
}
}