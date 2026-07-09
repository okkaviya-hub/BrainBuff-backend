package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SessionResultRequestDto {

    private Long traineeId;

    private Long exerciseId;

    private Integer rawScore;

    private Long completionTimeMs;

    private Double accuracyRate;

}