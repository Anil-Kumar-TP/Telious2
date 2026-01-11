package com.telious2.telious2.controller;

import com.telious2.telious2.dtos.EnrollmentCreateDto;
import com.telious2.telious2.dtos.EnrollmentResponseDto;
import com.telious2.telious2.service.EnrollmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/enrollment")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @PostMapping
    public EnrollmentResponseDto createEnrollment(@Valid @RequestBody EnrollmentCreateDto dto){
        return enrollmentService.create(dto);
    }
}
