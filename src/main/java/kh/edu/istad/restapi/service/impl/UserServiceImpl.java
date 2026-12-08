package kh.edu.istad.restapi.service.impl;

import kh.edu.istad.restapi.dto.UserAddDto;
import kh.edu.istad.restapi.dto.UserDto;
import kh.edu.istad.restapi.mapper.UserMapper;
import kh.edu.istad.restapi.model.User;
import kh.edu.istad.restapi.repository.UserRepository;
import kh.edu.istad.restapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

// User Service Implementation
@Service // refer to business logic and transaction
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public void deleteById(UUID id) {
      if(!userRepository.existsById(id)) {
          throw new ResponseStatusException(
                  HttpStatus.NOT_FOUND,
                  "User with id " + id + " does not exist"
          );
      }
      userRepository.deleteById(id);
    }

    @Override
    public UserDto addNew(UserAddDto userAddDto) {
       User user = new User();
       user.setId(UUID.randomUUID());
       user.setFullName(userAddDto.fullName());
       user.setUsername(userAddDto.username());
       user.setPassword(userAddDto.password());

       User savedUser = userRepository.save(user);
       return new UserDto(savedUser.getId(), savedUser.getFullName());

    }




    @Override
    public UserDto getById(UUID id) {
      return userRepository.findById(id)
              .map(userMapper::usertoUserDto)
              .orElseThrow(() -> new ResponseStatusException(
                      HttpStatus.NOT_FOUND, "User with id " + id + " does not exist"));

    }

    @Override
    public List<UserDto> getAll() {
         return userRepository.findAll()
                 .stream()
                 .map( userMapper::usertoUserDto)
                 .toList();
    }

    @Override
    public UserDto updateUserById(UserDto userDto) {
        return null;
    }

    @Override
    public UserDto updateById(UUID id, UserDto userDto) {
//         validate use id
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"
                ));
        user.setFullName(userDto.fullName());
        userRepository.save(user);
        return userMapper.usertoUserDto(user);
    }
}
