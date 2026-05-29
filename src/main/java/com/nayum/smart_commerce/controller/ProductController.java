package com.nayum.smart_commerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.nayum.smart_commerce.dto.ProductRequestDTO;
import com.nayum.smart_commerce.dto.ProductResponseDTO;
import com.nayum.smart_commerce.entity.Product;
import com.nayum.smart_commerce.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public ProductResponseDTO create(
            @Valid @RequestBody ProductRequestDTO dto) {

        Product product = productService.createProduct(dto);

        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getPrice()
        );
    }
}