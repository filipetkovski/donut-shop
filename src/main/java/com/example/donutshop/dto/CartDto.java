package com.example.donutshop.dto;

import com.example.donutshop.entity.AddProduct;
import com.example.donutshop.entity.UserEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartDto {
    private Long Id;
    private Double totalPrice = 0.0;
    private UserEntity createdBy;
    private List<AddProduct> cartProducts = new ArrayList<>();
}
