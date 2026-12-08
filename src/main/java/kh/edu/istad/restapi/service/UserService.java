package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.UserAddDto;
import kh.edu.istad.restapi.dto.UserDto;

import java.util.List;
import java.util.UUID;

public interface UserService {

    // Define business logic

    // 0. What is your logic?
    // 1. Return type តើត្រូវប្រគល់ទិន្នន័យអ្វីត្រឡប់មកវិញ?
    // 2. Parameter type

    UserDto updateById(UUID id, UserDto userDto);

    UserDto addNew(UserAddDto userAddDto);

    List<UserDto> getAll();

    UserDto getById(UUID id);

    void deleteById(UUID id);


    UserDto updateUserById(UserDto userDto);

}