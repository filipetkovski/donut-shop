package com.example.donutshop.service.impl;

import com.example.donutshop.dto.AddProductDto;
import com.example.donutshop.repository.AddProductRepository;
import com.example.donutshop.service.AddProductService;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.example.donutshop.mapper.AddProductMapper.mapToAddProductDto;

@Service
public class AddProductServiceImpl implements AddProductService {
    AddProductRepository addProductRepository;

    public AddProductServiceImpl(AddProductRepository addProductRepository) {
        this.addProductRepository = addProductRepository;
    }

    @Override
    public AddProductDto findById(Long product) {
        return mapToAddProductDto(addProductRepository.getById(product));
    }

    @Override
    public void deleteProducts(List<Long> productIds) {
        addProductRepository.deleteAllById(productIds);
    }
}
