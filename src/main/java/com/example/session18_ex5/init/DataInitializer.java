package com.example.session18_ex5.init;

import com.example.session18_ex5.model.*;
import com.example.session18_ex5.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(UserRepository userRepository,
                               ProductRepository productRepository,
                               OrderRepository orderRepository,
                               OrderItemRepository orderItemRepository,
                               PasswordEncoder passwordEncoder) {
        return args -> {
            // create users
            if (userRepository.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("password"));
                admin.setRole("ROLE_ADMIN");
                userRepository.save(admin);
            }

            if (userRepository.findByUsername("customer").isEmpty()) {
                User customer = new User();
                customer.setUsername("customer");
                customer.setPassword(passwordEncoder.encode("password"));
                customer.setRole("ROLE_CUSTOMER");
                userRepository.save(customer);
            }

            // create products
            Product p1 = new Product();
            p1.setName("Product A");
            p1.setPrice(new BigDecimal("10.00"));
            productRepository.save(p1);

            Product p2 = new Product();
            p2.setName("Product B");
            p2.setPrice(new BigDecimal("20.00"));
            productRepository.save(p2);

            // create order for customer (completed)
            User cust = userRepository.findByUsername("customer").orElseThrow();

            Order order = new Order();
            order.setUser(cust);
            order.setCreatedDate(LocalDateTime.now().minusDays(2));
            order.setStatus("COMPLETED");
            order.setTotal(new BigDecimal("30.00"));
            orderRepository.save(order);

            OrderItem oi1 = new OrderItem();
            oi1.setOrder(order);
            oi1.setProduct(p1);
            oi1.setQuantity(1);
            oi1.setPrice(p1.getPrice());
            orderItemRepository.save(oi1);

            OrderItem oi2 = new OrderItem();
            oi2.setOrder(order);
            oi2.setProduct(p2);
            oi2.setQuantity(1);
            oi2.setPrice(p2.getPrice());
            orderItemRepository.save(oi2);

            order.setItems(Arrays.asList(oi1, oi2));
            orderRepository.save(order);
        };
    }
}

