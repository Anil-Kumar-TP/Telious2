package com.telious2.telious2.controller;

import com.telious2.telious2.dtos.StudentResponseDto;
import com.telious2.telious2.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;


    @GetMapping
    public List<StudentResponseDto> getAll(){
        return studentService.getAll();
    }
}
