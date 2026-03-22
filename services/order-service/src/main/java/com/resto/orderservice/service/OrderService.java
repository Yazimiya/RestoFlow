package com.resto.orderservice.service;

import com.resto.orderservice.dto.CreateOrderRequest;
import com.resto.orderservice.entity.Order;
import com.resto.orderservice.entity.OrderItem;
import com.resto.orderservice.entity.OrderStatus;
import com.resto.orderservice.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    @Transactional
    public Order createOrder(CreateOrderRequest request) {
        // Считаем общую сумму
        BigDecimal total = request.getItems().stream()
                .map(item -> item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = Order.builder()
                .tableNumber(request.getTableNumber())
                .status(OrderStatus.NEW)
                .totalAmount(total)
                .build();

        // Добавляем позиции заказа
        for (var itemDto : request.getItems()) {
            OrderItem item = OrderItem.builder()
                    .order(order)
                    .menuItemId(itemDto.getMenuItemId())
                    .name(itemDto.getName())
                    .quantity(itemDto.getQuantity())
                    .price(itemDto.getPrice())
                    .build();
            order.getItems().add(item);
        }

        return orderRepository.save(order);
    }

    @Transactional(readOnly = true)
    public Order getOrder(String id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }

    public Order updateOrderStatus(String id, OrderStatus status) {
        Order order = getOrder(id);
        order.setStatus(status);
        return orderRepository.save(order);
    }
}