package com.telious2.telious2.service.impl;

import com.telious2.telious2.dtos.StudentResponseDto;
import com.telious2.telious2.repositories.StudentRepository;
import com.telious2.telious2.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;


    @Override
    public List<StudentResponseDto> getAll() {
        return studentRepository.findAll().stream().map(s->new StudentResponseDto(s.getId(),s.getStudentName(),s.getStudentAge(),s.getStudentPlace())).toList();
    }
}
