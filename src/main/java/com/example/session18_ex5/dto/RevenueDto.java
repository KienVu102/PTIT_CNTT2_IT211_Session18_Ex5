package com.example.session18_ex5.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RevenueDto {
    private String period;
    private BigDecimal total;
}

