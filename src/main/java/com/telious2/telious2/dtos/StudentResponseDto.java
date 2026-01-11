package com.telious2.telious2.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class StudentResponseDto {

    private Long id;
    private String studentName;
    private Integer studentAge;
    private String studentPlace;
}
