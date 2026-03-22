package com.resto.inventoryservice.repository;

import com.resto.inventoryservice.entity.InventoryTransaction;
import com.resto.inventoryservice.entity.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InventoryTransactionRepository extends JpaRepository<InventoryTransaction, String> {

    List<InventoryTransaction> findByIngredient(Ingredient ingredient);

    List<InventoryTransaction> findByIngredientId(String ingredientId);
}