package com.substring_auth.auth_app_backend.services;

import com.substring_auth.auth_app_backend.dtos.UserDto;
import com.substring_auth.auth_app_backend.entities.User;

public interface UserService {

    //create user
    UserDto createUser(UserDto userDto);
    UserDto getUserByEmail(String email);
    UserDto updateUser(UserDto userDto, String userId);

    void deleteUser(String userId);
    UserDto getUserById(String userId);
    Iterable<UserDto> getAllUsers();
}
