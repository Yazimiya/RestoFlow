package com.resto.inventoryservice.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateIngredientRequest {

    @NotEmpty(message = "Название обязательно")
    private String name;

    @NotEmpty(message = "Единица измерения обязательна")
    private String unit;

    @NotNull(message = "Количество обязательно")
    private BigDecimal quantity;

    @NotNull(message = "Минимальное количество обязательно")
    private BigDecimal minQuantity;
}