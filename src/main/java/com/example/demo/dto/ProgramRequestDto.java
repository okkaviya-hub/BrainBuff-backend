package com.example.demo.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProgramRequestDto {

    private String name;

    private String targetFocusArea;

    private Integer durationWeeks;

    private List<Long> exerciseIds;

}