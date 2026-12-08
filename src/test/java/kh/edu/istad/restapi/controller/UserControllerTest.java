package kh.edu.istad.restapi.controller;

import kh.edu.istad.restapi.model.User;
import kh.edu.istad.restapi.repository.UserRepository;
import kh.edu.istad.restapi.service.UserService;
import kh.edu.istad.restapi.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UserControllerTest {

    private UserController userController;
    private UserService userService;
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        userRepository = new UserRepository();
        userService = new UserServiceImpl(userRepository);
        userController = new UserController(userService);
    }

    @Test
    void testCreateNewUser() {
        CreateUserDto dto = new CreateUserDto("testuser", "pass123", "Test Fullname");
        User created = userController.createNewUser(dto);

        assertNotNull(created.id());
        assertEquals("testuser", created.username());
        assertEquals("pass123", created.password());
        assertEquals("Test Fullname", created.fullname());

        List<User> list = userController.getAll("Test Fullname");
        assertEquals(1, list.size());
        assertEquals("testuser", list.get(0).username());
    }
}

