package com.klu.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SubmissionRequest {
    private Long studentId;
    private Long courseId;
    private Long assignmentId;
    private String submissionText;
    private String fileName;
}