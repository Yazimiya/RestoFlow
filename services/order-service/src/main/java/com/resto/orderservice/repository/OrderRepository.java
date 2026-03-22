package com.resto.orderservice.repository;

import com.resto.orderservice.entity.Order;
import com.resto.orderservice.entity.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, String> {

    List<Order> findByTableNumber(Integer tableNumber);

    List<Order> findByStatus(OrderStatus status);

    List<Order> findByTableNumberAndStatus(Integer tableNumber, OrderStatus status);
}