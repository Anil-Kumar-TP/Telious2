package com.telious2.telious2.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EnrollmentCreateDto {

    private Long courseId;
    private Long studentId;
    private LocalDate enrollmentDate;
    private String remarks;
}
