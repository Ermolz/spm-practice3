package com.example.userservice.service;

import com.example.userservice.dto.CreateUserRequest;
import com.example.userservice.dto.UserDto;

import java.util.List;

public interface UserService {
    UserDto create(CreateUserRequest request);
    UserDto getById(Long id);
    List<UserDto> getAll();
    UserDto update(Long id, CreateUserRequest request);
    void delete(Long id);
}