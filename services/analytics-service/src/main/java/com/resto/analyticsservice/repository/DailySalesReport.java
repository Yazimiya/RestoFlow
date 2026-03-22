package com.resto.analyticsservice.repository;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DailySalesReport {
    private LocalDate saleDate;
    private String category;
    private BigDecimal revenue;
    private Long ordersCount;
}