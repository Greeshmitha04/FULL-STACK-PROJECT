package com.klu.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.klu.entity.LessonProgress;
import com.klu.service.ProgressService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/progress")
@RequiredArgsConstructor
public class ProgressController {

    private final ProgressService progressService;

    @PatchMapping("/{studentId}/{courseId}/lessons/{lessonId}")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<LessonProgress> markLessonComplete(@PathVariable Long studentId,
                                                             @PathVariable Long courseId,
                                                             @PathVariable Long lessonId) {
        return ResponseEntity.ok(progressService.markLessonComplete(studentId, courseId, lessonId));
    }
}