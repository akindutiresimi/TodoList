package com.services;

import com.dtos.requests.RegisterUserRequest;
import com.dtos.responses.RegisterUserResponse;

public interface UserService {

    RegisterUserResponse registerUser(RegisterUserRequest registerUserRequest);
}
