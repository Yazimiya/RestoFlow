package com.resto.orderservice.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class CreateOrderRequest {

    @NotNull(message = "Номер стола обязателен")
    private Integer tableNumber;

    @NotEmpty(message = "Заказ не может быть пустым")
    private List<OrderItemDto> items;

    @Data
    public static class OrderItemDto {
        private String menuItemId;
        private String name;
        private Integer quantity;
        private BigDecimal price;
    }
}