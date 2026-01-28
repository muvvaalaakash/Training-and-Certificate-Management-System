package com.trainingcert.app.controller;

import com.trainingcert.app.entity.Course;
import com.trainingcert.app.entity.CourseCategory;
import com.trainingcert.app.repository.CourseRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseRepository courseRepository;

    public CourseController(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    // Get all courses
    @GetMapping
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    // Get courses by category
    @GetMapping("/category/{category}")
    public List<Course> getCoursesByCategory(@PathVariable CourseCategory category) {
        return courseRepository.findByCategory(category);
    }
}
