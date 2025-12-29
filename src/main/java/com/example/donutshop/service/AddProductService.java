package com.example.donutshop.service;

import com.example.donutshop.dto.AddProductDto;
import com.example.donutshop.entity.AddProduct;

import java.util.List;

public interface AddProductService {
    AddProductDto findById(Long product);

    void deleteProducts(List<Long> productIds);
}
