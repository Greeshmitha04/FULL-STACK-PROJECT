package com.klu.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.klu.dto.ReviewRequest;
import com.klu.dto.SubmissionRequest;
import com.klu.entity.Assignment;
import com.klu.entity.Enrollment;
import com.klu.entity.Submission;
import com.klu.repository.AssignmentRepository;
import com.klu.repository.EnrollmentRepository;
import com.klu.repository.SubmissionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final AssignmentRepository assignmentRepository;

    public Submission submitAssignment(SubmissionRequest request) {
        Enrollment enrollment = enrollmentRepository.findByStudentIdAndCourseId(request.getStudentId(), request.getCourseId())
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));

        Assignment assignment = assignmentRepository.findById(request.getAssignmentId())
                .orElseThrow(() -> new RuntimeException("Assignment not found"));

        return submissionRepository.findByEnrollmentIdAndAssignmentId(enrollment.getId(), assignment.getId())
                .map(existing -> {
                    existing.setSubmissionText(request.getSubmissionText());
                    existing.setFileName(request.getFileName());
                    existing.setSubmittedAt(LocalDateTime.now());
                    return submissionRepository.save(existing);
                })
                .orElseGet(() -> {
                    Submission submission = Submission.builder()
                            .enrollment(enrollment)
                            .assignment(assignment)
                            .submissionText(request.getSubmissionText())
                            .fileName(request.getFileName())
                            .grade(null)
                            .feedback("")
                            .submittedAt(LocalDateTime.now())
                            .build();
                    return submissionRepository.save(submission);
                });
    }

    public Submission reviewSubmission(Long submissionId, ReviewRequest request) {
        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new RuntimeException("Submission not found"));

        submission.setFeedback(request.getFeedback());
        submission.setGrade(request.getGrade());
        return submissionRepository.save(submission);
    }

    public List<Submission> getSubmissionsByCourse(Long courseId) {
        return submissionRepository.findByEnrollmentCourseId(courseId);
    }
}