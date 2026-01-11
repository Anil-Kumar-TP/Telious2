package com.telious2.telious2.service.impl;

import com.telious2.telious2.dtos.EnrollmentReportDto;
import com.telious2.telious2.repositories.EnrollmentRepository;
import com.telious2.telious2.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {


    private final EnrollmentRepository enrollmentRepository;

    @Override
    public List<EnrollmentReportDto> getReport() {
        return enrollmentRepository.fetchReport();
    }
}
