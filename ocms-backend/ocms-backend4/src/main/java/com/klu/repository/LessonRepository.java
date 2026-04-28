package com.klu.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klu.entity.Lesson;

public interface LessonRepository extends JpaRepository<Lesson, Long> {
    long countByModuleCourseId(Long courseId);
}