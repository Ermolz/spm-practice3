package com.example.orderservice.service.impl;

import com.example.orderservice.config.UserClient;
import com.example.orderservice.dto.*;
import com.example.orderservice.entity.Order;
import com.example.orderservice.exception.ResourceNotFoundException;
import com.example.orderservice.repository.OrderRepository;
import com.example.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserClient userClient;

    @Override
    public OrderResponseDto createOrder(OrderRequestDto dto) {
        UserResponseDto user = userClient.getUserById(dto.getUserId());
        if (user == null) {
            throw new ResourceNotFoundException("User not found with id: " + dto.getUserId());
        }

        Order order = orderRepository.save(Order.builder()
                .product(dto.getProduct())
                .quantity(dto.getQuantity())
                .price(dto.getPrice())
                .userId(dto.getUserId())
                .build());

        return mapToResponse(order, user);
    }

    @Override
    public OrderResponseDto getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));

        UserResponseDto user = userClient.getUserById(order.getUserId());
        return mapToResponse(order, user);
    }

    @Override
    public List<OrderResponseDto> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(order -> mapToResponse(order, userClient.getUserById(order.getUserId())))
                .toList();
    }

    private OrderResponseDto mapToResponse(Order order, UserResponseDto user) {
        return OrderResponseDto.builder()
                .id(order.getId())
                .product(order.getProduct())
                .quantity(order.getQuantity())
                .price(order.getPrice())
                .user(user)
                .build();
    }
}