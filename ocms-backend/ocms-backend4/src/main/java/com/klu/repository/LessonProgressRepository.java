package com.klu.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klu.entity.LessonProgress;

public interface LessonProgressRepository extends JpaRepository<LessonProgress, Long> {
    long countByEnrollmentStudentId(Long studentId);
    List<LessonProgress> findByEnrollmentId(Long enrollmentId);
    Optional<LessonProgress> findByEnrollmentIdAndLessonId(Long enrollmentId, Long lessonId);
}