package com.klu.service;

import org.springframework.stereotype.Service;

import com.klu.dto.AdminDashboardResponse;
import com.klu.dto.EducatorDashboardResponse;
import com.klu.dto.StudentDashboardResponse;
import com.klu.entity.Role;
import com.klu.repository.*;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final EnrollmentRepository enrollmentRepository;
    private final LessonProgressRepository lessonProgressRepository;
    private final SubmissionRepository submissionRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    public StudentDashboardResponse getStudentDashboard(Long studentId) {
        return StudentDashboardResponse.builder()
                .enrolledCourses(enrollmentRepository.findByStudentId(studentId).size())
                .completedLessons(lessonProgressRepository.countByEnrollmentStudentId(studentId))
                .submittedAssignments(submissionRepository.countByEnrollmentStudentId(studentId))
                .build();
    }

    public EducatorDashboardResponse getEducatorDashboard(Long educatorId) {
        return EducatorDashboardResponse.builder()
                .myCourses(courseRepository.findByEducatorId(educatorId).size())
                .totalEnrollments(enrollmentRepository.countByCourseEducatorId(educatorId))
                .submissions(submissionRepository.countByEnrollmentCourseEducatorId(educatorId))
                .build();
    }

    public AdminDashboardResponse getAdminDashboard() {
        return AdminDashboardResponse.builder()
                .totalUsers(userRepository.count())
                .totalCourses(courseRepository.count())
                .totalEnrollments(enrollmentRepository.count())
                .totalStudents(userRepository.countByRole(Role.STUDENT))
                .totalEducators(userRepository.countByRole(Role.EDUCATOR))
                .totalAdmins(userRepository.countByRole(Role.ADMIN))
                .build();
    }
}