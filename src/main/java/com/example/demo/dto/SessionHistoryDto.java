package com.example.demo.dto;

import java.time.LocalDateTime;

public class SessionHistoryDto {

    private Long id;
    private Long exerciseId;
    private String exerciseName;
    private Integer rawScore;
    private Double accuracyRate;
    private LocalDateTime timestamp;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getExerciseId() { return exerciseId; }
    public void setExerciseId(Long exerciseId) { this.exerciseId = exerciseId; }

    public String getExerciseName() { return exerciseName; }
    public void setExerciseName(String exerciseName) { this.exerciseName = exerciseName; }

    public Integer getRawScore() { return rawScore; }
    public void setRawScore(Integer rawScore) { this.rawScore = rawScore; }

    public Double getAccuracyRate() { return accuracyRate; }
    public void setAccuracyRate(Double accuracyRate) { this.accuracyRate = accuracyRate; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}