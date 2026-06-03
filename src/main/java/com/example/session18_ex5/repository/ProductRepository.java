package com.example.session18_ex5.repository;

import com.example.session18_ex5.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}

