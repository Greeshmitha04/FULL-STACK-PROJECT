package com.klu.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EducatorDashboardResponse {
    private long myCourses;
    private long totalEnrollments;
    private long submissions;
}