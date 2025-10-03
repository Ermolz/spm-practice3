package com.example.orderservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequestDto {
    @NotBlank
    private String product;
    @NotNull
    private Integer quantity;
    @NotNull
    private Double price;
    @NotNull
    private Long userId;
}
