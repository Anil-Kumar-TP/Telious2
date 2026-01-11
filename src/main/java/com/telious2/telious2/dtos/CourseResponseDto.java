package com.telious2.telious2.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CourseResponseDto {

    private Long id;
    private String courseName;
    private String courseInstructor;
    private Integer courseFee;
}
