package com.klu.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.klu.entity.Enrollment;
import com.klu.entity.Lesson;
import com.klu.entity.LessonProgress;
import com.klu.repository.EnrollmentRepository;
import com.klu.repository.LessonProgressRepository;
import com.klu.repository.LessonRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProgressService {

    private final EnrollmentRepository enrollmentRepository;
    private final LessonRepository lessonRepository;
    private final LessonProgressRepository lessonProgressRepository;

    public LessonProgress markLessonComplete(Long studentId, Long courseId, Long lessonId) {
        Enrollment enrollment = enrollmentRepository.findByStudentIdAndCourseId(studentId, courseId)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));

        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new RuntimeException("Lesson not found"));

        return lessonProgressRepository.findByEnrollmentIdAndLessonId(enrollment.getId(), lessonId)
                .map(progress -> {
                    progress.setCompleted(true);
                    progress.setCompletedAt(LocalDateTime.now());
                    return lessonProgressRepository.save(progress);
                })
                .orElseGet(() -> {
                    LessonProgress progress = LessonProgress.builder()
                            .enrollment(enrollment)
                            .lesson(lesson)
                            .completed(true)
                            .completedAt(LocalDateTime.now())
                            .build();
                    return lessonProgressRepository.save(progress);
                });
    }
}