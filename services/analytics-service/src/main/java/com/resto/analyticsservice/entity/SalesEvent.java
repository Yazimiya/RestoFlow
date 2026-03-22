package com.resto.analyticsservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "sales_events")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SalesEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String eventId;

    private String orderId;
    private String menuItemId;
    private String category;
    private BigDecimal price;
    private BigDecimal cost;
    private Integer quantity;
    private LocalDateTime saleTime;
    private String waiterId;
}