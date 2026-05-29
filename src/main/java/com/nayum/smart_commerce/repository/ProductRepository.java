package com.nayum.smart_commerce.repository;

import com.nayum.smart_commerce.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}