package com.resto.inventoryservice.repository;

import com.resto.inventoryservice.entity.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface IngredientRepository extends JpaRepository<Ingredient, String> {

    Optional<Ingredient> findByName(String name);

    List<Ingredient> findByQuantityLessThanEqual(BigDecimal quantity);

    List<Ingredient> findAllByOrderByQuantityAsc();
}