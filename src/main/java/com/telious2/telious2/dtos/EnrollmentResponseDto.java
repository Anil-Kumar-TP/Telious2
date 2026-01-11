package com.telious2.telious2.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class EnrollmentResponseDto {

    private Long id;
    private String courseName;
    private String studentName;
    private String courseInstructor;
    private Integer courseFee;
    private LocalDate enrollmentDate;
    private String remarks;
}

