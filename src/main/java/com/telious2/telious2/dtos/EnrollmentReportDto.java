package com.telious2.telious2.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentReportDto {

    private Long id;
    private String courseName;
    private String studentName;
    private Integer courseFee;
    private String courseInstructor;
    private LocalDate enrollmentDate;
    private String remarks;
}
