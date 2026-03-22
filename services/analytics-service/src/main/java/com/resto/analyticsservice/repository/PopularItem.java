package com.resto.analyticsservice.repository;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PopularItem {
    private String menuItemId;
    private Long totalQuantity;
}