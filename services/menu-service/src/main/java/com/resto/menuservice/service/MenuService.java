package com.resto.menuservice.service;

import com.resto.menuservice.dto.CreateMenuItemRequest;
import com.resto.menuservice.entity.MenuItem;
import com.resto.menuservice.repository.MenuRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuService {

    private final MenuRepository menuRepository;

    public MenuItem createMenuItem(CreateMenuItemRequest request) {
        MenuItem item = MenuItem.builder()
                .name(request.getName())
                .category(request.getCategory())
                .price(request.getPrice())
                .isAvailable(request.isAvailable())
                .build();

        return menuRepository.save(item);
    }

    public List<MenuItem> getAllAvailableItems() {
        return menuRepository.findByIsAvailableTrue();
    }

    public MenuItem getById(String id) {
        return menuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Menu item not found: " + id));
    }

    // Добавьте этот метод:
    public void deleteItem(String id) {
        menuRepository.deleteById(id);
    }
}