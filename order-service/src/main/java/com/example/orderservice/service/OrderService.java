package com.example.orderservice.service;

import com.example.orderservice.dto.*;

import java.util.List;

public interface OrderService {
    OrderResponseDto createOrder(OrderRequestDto dto);
    OrderResponseDto getOrderById(Long id);
    List<OrderResponseDto> getAllOrders();
}