package com.utils;

import com.data.models.User;
import com.dtos.requests.RegisterUserRequest;
import com.dtos.responses.LoginUserResponse;
import com.dtos.responses.RegisterUserResponse;

public class UserMappers {

    public static User map(RegisterUserRequest registerUserRequest) {
        User user = new User();

        user.setFullName(registerUserRequest.getFullName());
        user.setEmail(registerUserRequest.getEmail());
        user.setPasswordHash(registerUserRequest.getPasswordHash());
        return user;
    }


    public static RegisterUserResponse mapRegistered(User user) {
        RegisterUserResponse response = new RegisterUserResponse();

        response.setFullName(user.getFullName());
        response.setId(user.getId());
        return response;
    }



    public static LoginUserResponse mapLoginUser(User user) {
        LoginUserResponse response = new LoginUserResponse();

        response.setId(user.getId());
        response.setEmail(user.getEmail());
        response.setFullName(user.getFullName());

        return response;

    }
}
