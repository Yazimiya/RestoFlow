package com.resto.menuservice.controller;

import com.resto.menuservice.dto.CreateMenuItemRequest;
import com.resto.menuservice.entity.MenuItem;
import com.resto.menuservice.service.MenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/menu")
@RequiredArgsConstructor
public class MenuController {

    private final MenuService menuService;

    @GetMapping
    public ResponseEntity<List<MenuItem>> getAllItems() {
        return ResponseEntity.ok(menuService.getAllAvailableItems());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> getItem(@PathVariable String id) {
        return ResponseEntity.ok(menuService.getById(id));
    }

    @PostMapping
    public ResponseEntity<MenuItem> createItem(@RequestBody CreateMenuItemRequest request) {
        return ResponseEntity.ok(menuService.createMenuItem(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable String id) {
        menuService.getById(id); // Проверка существования
        menuService.deleteItem(id); // Используем сервис
        return ResponseEntity.ok().build();
    }
}