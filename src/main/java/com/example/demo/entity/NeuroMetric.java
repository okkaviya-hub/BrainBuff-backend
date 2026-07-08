package com.example.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "neuro_metrics")
public class NeuroMetric {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "trainee_id")
    private Long traineeId;

    @Column(nullable = false)
    private Double focusScore;

    @Column(nullable = false)
    private Double memoryIndex;

    @Column(nullable = false)
    private Double processingSpeed;

    @Column(nullable = false)
    private LocalDateTime lastUpdated;
}
