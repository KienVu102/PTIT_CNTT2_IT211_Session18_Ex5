package com.example.session18_ex5.repository;

import com.example.session18_ex5.model.Order;
import com.example.session18_ex5.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);
    List<Order> findByStatus(String status);
}

