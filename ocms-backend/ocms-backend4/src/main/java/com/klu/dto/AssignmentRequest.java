package com.klu.dto;

import java.time.LocalDate;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AssignmentRequest {
    private String title;
    private LocalDate deadline;
    private String instructions;
    private String referenceFile;
}