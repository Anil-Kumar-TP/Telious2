package com.telious2.telious2.repositories;

import com.telious2.telious2.dtos.EnrollmentReportDto;
import com.telious2.telious2.entities.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment,Long> {

    @Query("""
            SELECT new com.telious2.telious2.dtos.EnrollmentReportDto(e.id,e.course.courseName,e.student.studentName,e.course.courseFee,e.course.courseInstructor,e.enrollmentDate,e.remarks)
            FROM Enrollment e
            """)
    List<EnrollmentReportDto> fetchReport();
}
