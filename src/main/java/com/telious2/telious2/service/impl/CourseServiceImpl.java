package com.telious2.telious2.service.impl;

import com.telious2.telious2.dtos.CourseResponseDto;
import com.telious2.telious2.repositories.CourseRepository;
import com.telious2.telious2.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;


    @Override
    public List<CourseResponseDto> getAll() {
        return courseRepository.findAll().stream().map(c-> new CourseResponseDto(c.getId(),c.getCourseName(),c.getCourseInstructor(),c.getCourseFee())).toList();
    }
}
