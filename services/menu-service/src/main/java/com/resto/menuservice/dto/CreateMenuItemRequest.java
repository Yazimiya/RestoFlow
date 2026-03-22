package com.resto.menuservice.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class CreateMenuItemRequest {

    private String name;
    private String category;
    private BigDecimal price;
    private boolean isAvailable;
    private RecipeDTO recipe;

    @Data
    public static class RecipeDTO {
        private List<IngredientDTO> ingredients;
        private List<String> steps;
        private Integer cookingTime;
    }

    @Data
    public static class IngredientDTO {
        private String ingredientId;
        private Integer quantity;
        private String unit;
    }
}