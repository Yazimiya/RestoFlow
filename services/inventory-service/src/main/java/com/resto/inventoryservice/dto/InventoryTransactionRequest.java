package com.resto.inventoryservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class InventoryTransactionRequest {

    @NotNull(message = "ID ингредиента обязателен")
    private String ingredientId;

    @NotNull(message = "Количество обязательно")
    private BigDecimal quantity;

    private String reason;
}