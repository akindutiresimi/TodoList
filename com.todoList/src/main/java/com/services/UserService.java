package com.services;

import com.dtos.requests.LoginUserRequest;
import com.dtos.requests.RegisterUserRequest;
import com.dtos.responses.LoginUserResponse;
import com.dtos.responses.RegisterUserResponse;

public interface UserService {

    RegisterUserResponse registerUser(RegisterUserRequest registerUserRequest);
    LoginUserResponse loginUser(LoginUserRequest UserRequest);
}
