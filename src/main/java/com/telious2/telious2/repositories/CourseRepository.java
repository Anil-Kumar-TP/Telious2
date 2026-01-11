package com.telious2.telious2.repositories;

import com.telious2.telious2.entities.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course,Long> {
}
