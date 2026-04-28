package com.klu.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.klu.dto.AssignmentRequest;
import com.klu.dto.CourseRequest;
import com.klu.dto.LessonRequest;
import com.klu.dto.ModuleRequest;
import com.klu.entity.Assignment;
import com.klu.entity.Course;
import com.klu.entity.CourseModule;
import com.klu.entity.Lesson;
import com.klu.service.CourseService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/all")
    public ResponseEntity<List<Course>> getAllCoursesPublic() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.getCourseById(id));
    }

    @GetMapping("/educator/{educatorId}")
    public ResponseEntity<List<Course>> getCoursesByEducator(@PathVariable Long educatorId) {
        return ResponseEntity.ok(courseService.getCoursesByEducator(educatorId));
    }

    @PostMapping("/educator/{educatorId}")
    @PreAuthorize("hasRole('EDUCATOR')")
    public ResponseEntity<Course> createCourse(@PathVariable Long educatorId, @RequestBody CourseRequest request) {
        return ResponseEntity.ok(courseService.createCourse(educatorId, request));
    }

    @PostMapping("/{courseId}/modules")
    @PreAuthorize("hasRole('EDUCATOR')")
    public ResponseEntity<CourseModule> addModule(@PathVariable Long courseId, @RequestBody ModuleRequest request) {
        return ResponseEntity.ok(courseService.addModule(courseId, request));
    }

    @PostMapping("/{courseId}/modules/{moduleId}/lessons")
    @PreAuthorize("hasRole('EDUCATOR')")
    public ResponseEntity<Lesson> addLesson(@PathVariable Long courseId,
                                            @PathVariable Long moduleId,
                                            @RequestBody LessonRequest request) {
        return ResponseEntity.ok(courseService.addLesson(courseId, moduleId, request));
    }

    @PostMapping("/{courseId}/assignments")
    @PreAuthorize("hasRole('EDUCATOR')")
    public ResponseEntity<Assignment> addAssignment(@PathVariable Long courseId,
                                                    @RequestBody AssignmentRequest request) {
        return ResponseEntity.ok(courseService.addAssignment(courseId, request));
    }
}