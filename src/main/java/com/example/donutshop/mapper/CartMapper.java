package com.example.donutshop.mapper;

import com.example.donutshop.dto.CartDto;
import com.example.donutshop.entity.Cart;

public class CartMapper {

    public static Cart mapToCart(CartDto cartDto) {
        Cart cart = Cart.builder()
                .createdBy(cartDto.getCreatedBy())
                .Id(cartDto.getId())
                .cartProducts(cartDto.getCartProducts())
                .totalPrice(cartDto.getTotalPrice())
                .build();
        return cart;
    }

    public static CartDto mapToCartDto(Cart cart) {
        CartDto cartDto = CartDto.builder()
                .createdBy(cart.getCreatedBy())
                .Id(cart.getId())
                .cartProducts(cart.getCartProducts())
                .totalPrice(cart.getTotalPrice())
                .build();
        return cartDto;
    }
}
