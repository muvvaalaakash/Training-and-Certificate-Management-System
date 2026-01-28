package com.trainingcert.app.repository;

import com.trainingcert.app.entity.Course;
import com.trainingcert.app.entity.CourseCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByCategory(CourseCategory category);
}
