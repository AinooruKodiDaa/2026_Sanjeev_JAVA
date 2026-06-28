package com.sanjeev.rest_api.service;

import com.sanjeev.rest_api.dto.UserCreateRequest;
import com.sanjeev.rest_api.dto.UserPatchRequest;
import com.sanjeev.rest_api.dto.UserResponse;
import com.sanjeev.rest_api.dto.UserUpdateRequest;

import java.util.List;

public interface UserService {

    List<UserResponse> getAllUsers();

    UserResponse getUserById(String id);

    UserResponse createUser(UserCreateRequest request);

    UserResponse updateUser(String id, UserUpdateRequest request);

    UserResponse patchUser(String id, UserPatchRequest request);

    void deleteUser(String id);

}