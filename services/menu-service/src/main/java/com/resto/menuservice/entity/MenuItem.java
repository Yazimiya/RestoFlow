package com.resto.menuservice.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.util.List;

@Document(collection = "menu_items")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MenuItem {

    @Id
    private String id;

    private String name;
    private String category;
    private BigDecimal price;
    private BigDecimal cost;
    private boolean isAvailable;

    private Recipe recipe;

    @Data
    @Builder
    public static class Recipe {
        private List<Ingredient> ingredients;
        private List<String> steps;
        private Integer cookingTime;
    }

    @Data
    @Builder
    public static class Ingredient {
        private String ingredientId;
        private Integer quantity;
        private String unit;
    }
}