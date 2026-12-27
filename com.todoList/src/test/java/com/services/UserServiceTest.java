package com.services;

import com.data.repositories.UserRepository;
import com.dtos.requests.RegisterUserRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UserServiceTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
    }


    @Test
    void testThatICanRegisterOneUser_CountEqualOne() {

        assertEquals(0, userRepository.count());

        RegisterUserRequest registerUserRequest = new RegisterUserRequest();
        registerUserRequest.setEmail("email@email");
        registerUserRequest.setFullName("Adebayo Steven");
        registerUserRequest.setPasswordHash("Adebayo@#$%");
        userService.registerUser(registerUserRequest);
        assertEquals(1, userRepository.count());
    }


    @Test
    void testThatICanRegisterAnotherUser_CountAddOneMore() {

        assertEquals(0, userRepository.count());

        RegisterUserRequest registerUserRequest = new RegisterUserRequest();
        registerUserRequest.setEmail("emailstay@email");
        registerUserRequest.setFullName("Adeba Stay");
        registerUserRequest.setPasswordHash("Adeba1234");
        userService.registerUser(registerUserRequest);

        registerUserRequest.setEmail("email@email");
        registerUserRequest.setFullName("Adebayo Steven");
        registerUserRequest.setPasswordHash("Adebayo@#$%");
        userService.registerUser(registerUserRequest);
        assertEquals(2, userRepository.count());
    }


    @Test
    void testThatICannotRegisterSameEmailTwice_CountStaysOne() {

        assertEquals(0, userRepository.count());

        RegisterUserRequest registerUserRequest = new RegisterUserRequest();
        registerUserRequest.setEmail("email@email");
        registerUserRequest.setFullName("Adebayo Steven");
        registerUserRequest.setPasswordHash("Adebayo@#$%");
        userService.registerUser(registerUserRequest);

        assertThrows(RuntimeException.class, () -> userService.registerUser(registerUserRequest));
        assertEquals(1, userRepository.count());
    }
}