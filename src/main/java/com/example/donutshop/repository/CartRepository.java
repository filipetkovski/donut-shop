package com.example.donutshop.repository;

import com.example.donutshop.entity.Cart;
import com.example.donutshop.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {

    Cart getById(Long cartId);

    Cart findByCreatedBy(UserEntity user);
}
