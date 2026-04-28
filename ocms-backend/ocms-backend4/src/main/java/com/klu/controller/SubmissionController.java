package com.klu.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.klu.dto.ReviewRequest;
import com.klu.dto.SubmissionRequest;
import com.klu.entity.Submission;
import com.klu.service.SubmissionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
public class SubmissionController {

    private final SubmissionService submissionService;

    @PostMapping
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<Submission> submitAssignment(@RequestBody SubmissionRequest request) {
        return ResponseEntity.ok(submissionService.submitAssignment(request));
    }

    @PatchMapping("/{submissionId}/review")
    @PreAuthorize("hasRole('EDUCATOR')")
    public ResponseEntity<Submission> reviewSubmission(@PathVariable Long submissionId,
                                                       @RequestBody ReviewRequest request) {
        return ResponseEntity.ok(submissionService.reviewSubmission(submissionId, request));
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<Submission>> getSubmissionsByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(submissionService.getSubmissionsByCourse(courseId));
    }
}