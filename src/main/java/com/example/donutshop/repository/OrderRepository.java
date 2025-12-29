package com.example.donutshop.repository;

import com.example.donutshop.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
    Order getById(Long orderId);

    Order findByCode(String code);
}
