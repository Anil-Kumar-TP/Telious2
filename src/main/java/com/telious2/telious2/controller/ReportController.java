package com.telious2.telious2.controller;

import com.telious2.telious2.dtos.EnrollmentReportDto;
import com.telious2.telious2.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/report")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping
    public List<EnrollmentReportDto> getReport(){
       return reportService.getReport();
    }
}
