package com.klu.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.klu.dto.AssignmentRequest;
import com.klu.dto.CourseRequest;
import com.klu.dto.LessonRequest;
import com.klu.dto.ModuleRequest;
import com.klu.entity.*;
import com.klu.repository.*;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final UserRepository userRepository;
    private final CourseModuleRepository moduleRepository;
    private final LessonRepository lessonRepository;
    private final AssignmentRepository assignmentRepository;

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }

    public List<Course> getCoursesByEducator(Long educatorId) {
        return courseRepository.findByEducatorId(educatorId);
    }

    public Course createCourse(Long educatorId, CourseRequest request) {
        User educator = userRepository.findById(educatorId)
                .orElseThrow(() -> new RuntimeException("Educator not found"));

        Course course = Course.builder()
                .title(request.getTitle())
                .category(request.getCategory())
                .level(request.getLevel())
                .price(request.getPrice())
                .thumbnail(request.getThumbnail())
                .description(request.getDescription())
                .educator(educator)
                .build();

        return courseRepository.save(course);
    }

    public CourseModule addModule(Long courseId, ModuleRequest request) {
        Course course = getCourseById(courseId);

        CourseModule module = CourseModule.builder()
                .title(request.getTitle())
                .course(course)
                .build();

        return moduleRepository.save(module);
    }

    public Lesson addLesson(Long courseId, Long moduleId, LessonRequest request) {
        CourseModule module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new RuntimeException("Module not found"));

        if (!module.getCourse().getId().equals(courseId)) {
            throw new RuntimeException("Module does not belong to this course");
        }

        Lesson lesson = Lesson.builder()
                .title(request.getTitle())
                .duration(request.getDuration())
                .videoUrl(request.getVideoUrl())
                .notes(request.getNotes())
                .downloadUrl(request.getDownloadUrl())
                .module(module)
                .build();

        return lessonRepository.save(lesson);
    }

    public Assignment addAssignment(Long courseId, AssignmentRequest request) {
        Course course = getCourseById(courseId);

        Assignment assignment = Assignment.builder()
                .title(request.getTitle())
                .deadline(request.getDeadline())
                .instructions(request.getInstructions())
                .referenceFile(request.getReferenceFile())
                .course(course)
                .build();

        return assignmentRepository.save(assignment);
    }
}