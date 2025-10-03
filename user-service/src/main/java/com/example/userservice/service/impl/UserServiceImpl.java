package com.example.userservice.service.impl;

import com.example.userservice.dto.CreateUserRequest;
import com.example.userservice.dto.UserDto;
import com.example.userservice.entity.UserEntity;
import com.example.userservice.exception.ResourceConflictException;
import com.example.userservice.exception.ResourceNotFoundException;
import com.example.userservice.mapper.UserMapper;
import com.example.userservice.repository.UserRepository;
import com.example.userservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {


    private final UserRepository repository;


    @Override
    @Transactional
    public UserDto create(CreateUserRequest request) {
        if (repository.existsByEmail(request.getEmail())) {
            throw new ResourceConflictException("User with email already exists");
        }
        UserEntity entity = UserMapper.fromCreateRequest(request);
        UserEntity saved = repository.save(entity);
        return UserMapper.toDto(saved);
    }


    @Override
    @Transactional(readOnly = true)
    public UserDto getById(Long id) {
        UserEntity e = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id=" + id));
        return UserMapper.toDto(e);
    }


    @Override
    @Transactional(readOnly = true)
    public List<UserDto> getAll() {
        return repository.findAll().stream().map(UserMapper::toDto).collect(Collectors.toList());
    }


    @Override
    @Transactional
    public UserDto update(Long id, CreateUserRequest request) {
        UserEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id=" + id));


        if (!entity.getEmail().equals(request.getEmail()) && repository.existsByEmail(request.getEmail())) {
            throw new ResourceConflictException("Email already in use");
        }


        UserMapper.updateEntityFromDto(entity, request);
        UserEntity saved = repository.save(entity);
        return UserMapper.toDto(saved);
    }


    @Override
    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("User not found with id=" + id);
        }
        repository.deleteById(id);
    }
}