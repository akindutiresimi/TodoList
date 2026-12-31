package com.controllers;

import com.dtos.requests.RegisterUserRequest;
import com.dtos.responses.ApiResponse;
import com.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/UserRegisterion")
    public ResponseEntity<ApiResponse> registerUser(@RequestBody RegisterUserRequest registerUserRequest) {
        try{
            return new ResponseEntity<>(new ApiResponse(true, userService.registerUser(registerUserRequest)), HttpStatus.CREATED);
        }
        catch (Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }


}