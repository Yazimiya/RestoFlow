package com.resto.analyticsservice.controller;

import com.resto.analyticsservice.dto.SalesEventRequest;
import com.resto.analyticsservice.entity.SalesEvent;
import com.resto.analyticsservice.repository.DailySalesReport;
import com.resto.analyticsservice.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    @PostMapping("/sales")
    public ResponseEntity<SalesEvent> recordSale(@RequestBody SalesEventRequest request) {
        return ResponseEntity.ok(analyticsService.recordSale(request));
    }

    @GetMapping("/sales/daily")
    public ResponseEntity<List<DailySalesReport>> getDailyReport(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return ResponseEntity.ok(analyticsService.getDailyReport(from, to));
    }

    @GetMapping("/sales/range")
    public ResponseEntity<List<SalesEvent>> getSalesByRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return ResponseEntity.ok(analyticsService.getSalesByDateRange(from, to));
    }
}