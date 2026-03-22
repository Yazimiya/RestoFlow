package com.resto.inventoryservice.service;

import com.resto.inventoryservice.dto.CreateIngredientRequest;
import com.resto.inventoryservice.dto.InventoryTransactionRequest;
import com.resto.inventoryservice.entity.Ingredient;
import com.resto.inventoryservice.entity.InventoryTransaction;
import com.resto.inventoryservice.entity.TransactionType;
import com.resto.inventoryservice.repository.IngredientRepository;
import com.resto.inventoryservice.repository.InventoryTransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final IngredientRepository ingredientRepository;
    private final InventoryTransactionRepository transactionRepository;

    @Transactional
    public Ingredient createIngredient(CreateIngredientRequest request) {
        Ingredient ingredient = Ingredient.builder()
                .name(request.getName())
                .unit(request.getUnit())
                .quantity(request.getQuantity())
                .minQuantity(request.getMinQuantity())
                .build();
        return ingredientRepository.save(ingredient);
    }

    @Transactional
    public Ingredient receiptIngredient(InventoryTransactionRequest request) {
        Ingredient ingredient = getIngredient(request.getIngredientId());
        ingredient.setQuantity(ingredient.getQuantity().add(request.getQuantity()));

        InventoryTransaction transaction = InventoryTransaction.builder()
                .ingredient(ingredient)
                .type(TransactionType.RECEIPT)
                .quantity(request.getQuantity())
                .reason(request.getReason())
                .build();
        transactionRepository.save(transaction);

        return ingredientRepository.save(ingredient);
    }

    @Transactional
    public Ingredient writeOffIngredient(InventoryTransactionRequest request) {
        Ingredient ingredient = getIngredient(request.getIngredientId());

        if (ingredient.getQuantity().compareTo(request.getQuantity()) < 0) {
            throw new RuntimeException("Недостаточно ингредиента на складе");
        }

        ingredient.setQuantity(ingredient.getQuantity().subtract(request.getQuantity()));

        InventoryTransaction transaction = InventoryTransaction.builder()
                .ingredient(ingredient)
                .type(TransactionType.WRITE_OFF)
                .quantity(request.getQuantity())
                .reason(request.getReason())
                .build();
        transactionRepository.save(transaction);

        return ingredientRepository.save(ingredient);
    }

    public List<Ingredient> getAllIngredients() {
        return ingredientRepository.findAllByOrderByQuantityAsc();
    }

    public Ingredient getIngredient(String id) {
        return ingredientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ingredient not found: " + id));
    }

    public List<Ingredient> getLowStockIngredients() {
        return ingredientRepository.findByQuantityLessThanEqual(BigDecimal.ZERO);
    }
}