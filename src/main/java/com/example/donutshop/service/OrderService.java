package com.example.donutshop.service;

import com.example.donutshop.dto.CartDto;
import com.example.donutshop.dto.OrderDto;
import com.example.donutshop.entity.AddProduct;
import com.example.donutshop.entity.Cart;
import com.example.donutshop.entity.Order;
import com.example.donutshop.entity.UserEntity;

import java.util.List;

public interface OrderService {
    void makeOrder(List<AddProduct> addProducts, UserEntity user, double price);

    List<OrderDto> getByUser(UserEntity user);

    List<OrderDto> getWaitingOrders();

    void deleteById(Long orderId);

    OrderDto findById(Long orderId);

    void markAsDone(Long orderId);

    Order findByCode(String code);

    void markAsDelivering(Long orderId);

    List<OrderDto> getDeliveringOrders();
}
