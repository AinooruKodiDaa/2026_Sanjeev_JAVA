package com.sanjeev.rest_api.service.impl;

import com.sanjeev.rest_api.dto.UserCreateRequest;
import com.sanjeev.rest_api.dto.UserPatchRequest;
import com.sanjeev.rest_api.dto.UserResponse;
import com.sanjeev.rest_api.dto.UserUpdateRequest;
import com.sanjeev.rest_api.entity.User;
import com.sanjeev.rest_api.exception.UserNotFoundException;
import com.sanjeev.rest_api.mapper.UserMapper;
import com.sanjeev.rest_api.repository.UserRepository;
import com.sanjeev.rest_api.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(userMapper::toResponse)
                .toList();

    }

    @Override
    public UserResponse getUserById(String id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        return userMapper.toResponse(user);

    }

    @Override
    public UserResponse createUser(UserCreateRequest request) {

        User user = userMapper.toEntity(request);

        User savedUser = userRepository.save(user);

        return userMapper.toResponse(savedUser);

    }

    @Override
    public UserResponse updateUser(
            String id,
            UserUpdateRequest request) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        existingUser.setFirstName(request.getFirstName());
        existingUser.setLastName(request.getLastName());
        existingUser.setEmail(request.getEmail());
        existingUser.setAge(request.getAge());

        User updatedUser = userRepository.save(existingUser);

        return userMapper.toResponse(updatedUser);

    }

    @Override
    public UserResponse patchUser(
            String id,
            UserPatchRequest request) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        if (request.getFirstName() != null)
            existingUser.setFirstName(request.getFirstName());

        if (request.getLastName() != null)
            existingUser.setLastName(request.getLastName());

        if (request.getEmail() != null)
            existingUser.setEmail(request.getEmail());

        if (request.getAge() != null)
            existingUser.setAge(request.getAge());

        User updatedUser = userRepository.save(existingUser);

        return userMapper.toResponse(updatedUser);

    }

    @Override
    public void deleteUser(String id) {
        userRepository.deleteById(id);
    }
}