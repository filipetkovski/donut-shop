package com.example.donutshop.dto;

import com.example.donutshop.entity.AddProduct;
import com.example.donutshop.entity.Status;
import com.example.donutshop.entity.UserEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDto {
    private Long Id;
    private String code;
    private Double price;
    private UserEntity createdBy;
    private List<AddProduct> orderProducts = new ArrayList<>();
    private Status status;
    private LocalDateTime createdOn;
    private LocalDateTime updatedOn;
}
