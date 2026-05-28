package com.app.ecom.service;

import com.app.ecom.dto.UserRequest;
import com.app.ecom.dto.UserResponse;
import com.app.ecom.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    List<UserResponse> fetchAllUsers();

    void createUser(UserRequest userRequest);

    Optional<UserResponse> getUserById(Long id);

    boolean updateUserById(UserRequest updateUserRequest, Long id);
}
