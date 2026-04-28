package com.klu.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentDashboardResponse {
    private long enrolledCourses;
    private long completedLessons;
    private long submittedAssignments;
}