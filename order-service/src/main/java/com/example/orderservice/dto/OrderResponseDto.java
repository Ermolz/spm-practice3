package com.example.orderservice.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponseDto {
    private Long id;
    private String product;
    private Integer quantity;
    private Double price;
    private UserResponseDto user;
}