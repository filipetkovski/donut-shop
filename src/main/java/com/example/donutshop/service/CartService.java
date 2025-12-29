package com.example.donutshop.service;

import com.example.donutshop.dto.AddProductDto;
import com.example.donutshop.dto.CartDto;
import com.example.donutshop.dto.ProductDto;
import com.example.donutshop.entity.Cart;
import com.example.donutshop.entity.UserEntity;


public interface CartService {

    void save(UserEntity user, ProductDto productDto, Integer quantity);

    void remove(AddProductDto addProductDto, UserEntity user);

    CartDto getByCreatedBy(UserEntity user);

    void deleteById(Long cartId);

    void saveCart(UserEntity user);

    Cart findById(Long cartId);

    void deleteProducts(Cart cart);
}
