package com.resto.analyticsservice.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class SalesEventRequest {
    private String orderId;
    private String menuItemId;
    private String category;
    private BigDecimal price;
    private BigDecimal cost;
    private Integer quantity;
    private LocalDateTime saleTime;
    private String waiterId;
}