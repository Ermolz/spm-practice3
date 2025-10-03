package com.example.userservice.mapper;

import com.example.userservice.dto.CreateUserRequest;
import com.example.userservice.dto.UserDto;
import com.example.userservice.entity.UserEntity;

public class UserMapper {


    public static UserDto toDto(UserEntity e) {
        if (e == null) return null;
        return UserDto.builder()
                .id(e.getId())
                .email(e.getEmail())
                .firstName(e.getFirstName())
                .lastName(e.getLastName())
                .createdAt(e.getCreatedAt())
                .build();
    }


    public static UserEntity fromCreateRequest(CreateUserRequest r) {
        if (r == null) return null;
        return UserEntity.builder()
                .email(r.getEmail())
                .firstName(r.getFirstName())
                .lastName(r.getLastName())
                .build();
    }


    public static void updateEntityFromDto(UserEntity entity, CreateUserRequest r) {
        if (r.getEmail() != null) entity.setEmail(r.getEmail());
        entity.setFirstName(r.getFirstName());
        entity.setLastName(r.getLastName());
    }
}