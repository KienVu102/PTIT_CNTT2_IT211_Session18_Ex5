package com.example.session18_ex5.controller;

import com.example.session18_ex5.dto.RevenueDto;
import com.example.session18_ex5.service.ReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/revenue")
    public ResponseEntity<List<RevenueDto>> revenue(@RequestParam(required = false) String type) {
        List<RevenueDto> data = reportService.revenueBy(type);
        return ResponseEntity.ok(data);
    }
}

