package com.klu.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.klu.dto.AdminDashboardResponse;
import com.klu.dto.EducatorDashboardResponse;
import com.klu.dto.StudentDashboardResponse;
import com.klu.service.DashboardService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/student/{studentId}")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<StudentDashboardResponse> getStudentDashboard(@PathVariable Long studentId) {
        return ResponseEntity.ok(dashboardService.getStudentDashboard(studentId));
    }

    @GetMapping("/educator/{educatorId}")
    @PreAuthorize("hasRole('EDUCATOR')")
    public ResponseEntity<EducatorDashboardResponse> getEducatorDashboard(@PathVariable Long educatorId) {
        return ResponseEntity.ok(dashboardService.getEducatorDashboard(educatorId));
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AdminDashboardResponse> getAdminDashboard() {
        return ResponseEntity.ok(dashboardService.getAdminDashboard());
    }
}