package com.services;

import com.data.repositories.UserRepository;
import com.dtos.requests.RegisterUserRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UserServiceTest {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;


    @Test
    void testThatICanRegisterOneUser_CountEqualOne() {
//        UserRepository.deleteAll();
//        assertEquals(UserRepository.count(),0);
//
        RegisterUserRequest registerUserRequest = new RegisterUserRequest();
        registerUserRequest.setEmail("email@email");
        registerUserRequest.setFullName("Adebayo Steven");
        registerUserRequest.setPasswordHash("Adebayo@#$%");
        assertEquals(userRepository.count(), 1);
    }




}