package com.resto.analyticsservice.service;

import com.resto.analyticsservice.dto.SalesEventRequest;
import com.resto.analyticsservice.entity.SalesEvent;
import com.resto.analyticsservice.repository.DailySalesReport;
import com.resto.analyticsservice.repository.SalesEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final SalesEventRepository salesEventRepository;

    public SalesEvent recordSale(SalesEventRequest request) {
        SalesEvent event = SalesEvent.builder()
                .orderId(request.getOrderId())
                .menuItemId(request.getMenuItemId())
                .category(request.getCategory())
                .price(request.getPrice())
                .cost(request.getCost())
                .quantity(request.getQuantity())
                .saleTime(request.getSaleTime() != null ? request.getSaleTime() : LocalDate.now().atStartOfDay())
                .waiterId(request.getWaiterId())
                .build();

        return salesEventRepository.save(event);
    }

    public List<DailySalesReport> getDailyReport(LocalDate from, LocalDate to) {
        return salesEventRepository.getDailySalesReport(from, to);
    }

    public List<SalesEvent> getSalesByDateRange(LocalDate from, LocalDate to) {
        return salesEventRepository.findByDateRange(from, to);
    }
}