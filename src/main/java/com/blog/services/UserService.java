package com.blog.services;

import com.blog.payloads.UserDto;

import java.util.List;

public interface UserService {

    UserDto registerNewuser(UserDto userDto);

    UserDto createUser(UserDto userDto);

    UserDto updateUsers(UserDto userDto, Integer userId);

    UserDto getUserById(Integer userId);

    List<UserDto> getAllUsers();

    void deleteUserById(Integer userId);
}
