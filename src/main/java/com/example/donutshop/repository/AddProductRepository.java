package com.example.donutshop.repository;

import com.example.donutshop.entity.AddProduct;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddProductRepository extends JpaRepository<AddProduct, Long> {
    AddProduct getById(Long addProductId);
}
