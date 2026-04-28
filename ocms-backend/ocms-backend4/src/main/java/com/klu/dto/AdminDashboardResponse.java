package com.klu.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminDashboardResponse {
    private long totalUsers;
    private long totalCourses;
    private long totalEnrollments;
    private long totalStudents;
    private long totalEducators;
    private long totalAdmins;
}