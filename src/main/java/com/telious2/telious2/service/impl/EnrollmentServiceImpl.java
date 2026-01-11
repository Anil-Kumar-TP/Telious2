package com.telious2.telious2.service.impl;

import com.telious2.telious2.dtos.EnrollmentCreateDto;
import com.telious2.telious2.dtos.EnrollmentResponseDto;
import com.telious2.telious2.entities.Course;
import com.telious2.telious2.entities.Enrollment;
import com.telious2.telious2.entities.Student;
import com.telious2.telious2.repositories.CourseRepository;
import com.telious2.telious2.repositories.EnrollmentRepository;
import com.telious2.telious2.repositories.StudentRepository;
import com.telious2.telious2.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;


    @Override
    public EnrollmentResponseDto create(EnrollmentCreateDto dto) {
        Course course = courseRepository.findById(dto.getCourseId()).orElseThrow(()->new IllegalArgumentException("Course not found"));

        Student student = studentRepository.findById(dto.getStudentId()).orElseThrow(()->new IllegalArgumentException("Student not found"));

        Enrollment enrollment = new Enrollment();
        enrollment.setCourse(course);
        enrollment.setStudent(student);
        enrollment.setEnrollmentDate(dto.getEnrollmentDate());
        enrollment.setRemarks(dto.getRemarks());

        Enrollment saved = enrollmentRepository.save(enrollment);

        return new EnrollmentResponseDto(saved.getId(),saved.getCourse().getCourseName(),saved.getStudent().getStudentName(),saved.getCourse().getCourseInstructor(),saved.getCourse().getCourseFee(),saved.getEnrollmentDate(),saved.getRemarks());
    }
}
