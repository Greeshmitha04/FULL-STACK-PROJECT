package com.klu.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klu.entity.Submission;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    long countByEnrollmentStudentId(Long studentId);
    long countByEnrollmentCourseEducatorId(Long educatorId);
    List<Submission> findByEnrollmentCourseId(Long courseId);
    Optional<Submission> findByEnrollmentIdAndAssignmentId(Long enrollmentId, Long assignmentId);
}