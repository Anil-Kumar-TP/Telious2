package com.telious2.telious2.service;

import com.telious2.telious2.dtos.EnrollmentCreateDto;
import com.telious2.telious2.dtos.EnrollmentResponseDto;

public interface EnrollmentService {

    EnrollmentResponseDto create(EnrollmentCreateDto dto);
}
