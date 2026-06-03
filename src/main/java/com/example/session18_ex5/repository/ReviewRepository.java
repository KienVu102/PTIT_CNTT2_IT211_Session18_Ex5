package com.example.session18_ex5.repository;

import com.example.session18_ex5.model.Review;
import com.example.session18_ex5.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByProduct(Product product);
}

