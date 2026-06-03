package com.example.session18_ex5.service;

import com.example.session18_ex5.dto.RevenueDto;
import com.example.session18_ex5.model.Order;
import com.example.session18_ex5.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Year;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ReportService {

    private final OrderRepository orderRepository;

    public ReportService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<RevenueDto> revenueBy(String type) {
        List<Order> orders = orderRepository.findByStatus("COMPLETED");

        if (type == null) type = "month";
        String t = type.toLowerCase();

        Map<String, BigDecimal> map = new LinkedHashMap<>();

        switch (t) {
            case "day":
                map = orders.stream()
                        .collect(Collectors.groupingBy(o -> o.getCreatedDate().toLocalDate().toString(), LinkedHashMap::new,
                                Collectors.mapping(Order::getTotal, Collectors.reducing(BigDecimal.ZERO, BigDecimal::add))));
                break;
            case "year":
                map = orders.stream()
                        .collect(Collectors.groupingBy(o -> Integer.toString(o.getCreatedDate().getYear()), LinkedHashMap::new,
                                Collectors.mapping(Order::getTotal, Collectors.reducing(BigDecimal.ZERO, BigDecimal::add))));
                break;
            case "month":
            default:
                map = orders.stream()
                        .collect(Collectors.groupingBy(o -> {
                            YearMonth ym = YearMonth.from(o.getCreatedDate());
                            return ym.toString();
                        }, LinkedHashMap::new,
                                Collectors.mapping(Order::getTotal, Collectors.reducing(BigDecimal.ZERO, BigDecimal::add))));
                break;
        }

        return map.entrySet().stream()
                .map(e -> new RevenueDto(e.getKey(), e.getValue()))
                .collect(Collectors.toList());
    }
}

