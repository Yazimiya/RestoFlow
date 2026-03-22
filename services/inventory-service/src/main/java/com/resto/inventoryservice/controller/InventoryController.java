package com.resto.inventoryservice.controller;

import com.resto.inventoryservice.dto.CreateIngredientRequest;
import com.resto.inventoryservice.dto.InventoryTransactionRequest;
import com.resto.inventoryservice.entity.Ingredient;
import com.resto.inventoryservice.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @GetMapping
    public ResponseEntity<List<Ingredient>> getAllIngredients() {
        return ResponseEntity.ok(inventoryService.getAllIngredients());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ingredient> getIngredient(@PathVariable String id) {
        return ResponseEntity.ok(inventoryService.getIngredient(id));
    }

    @PostMapping
    public ResponseEntity<Ingredient> createIngredient(@Valid @RequestBody CreateIngredientRequest request) {
        return ResponseEntity.ok(inventoryService.createIngredient(request));
    }

    @PostMapping("/receipt")
    public ResponseEntity<Ingredient> receipt(@Valid @RequestBody InventoryTransactionRequest request) {
        return ResponseEntity.ok(inventoryService.receiptIngredient(request));
    }

    @PostMapping("/write-off")
    public ResponseEntity<Ingredient> writeOff(@Valid @RequestBody InventoryTransactionRequest request) {
        return ResponseEntity.ok(inventoryService.writeOffIngredient(request));
    }
}