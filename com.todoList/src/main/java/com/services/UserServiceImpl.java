package com.services;

import com.data.models.User;
import com.data.repositories.UserRepository;
import com.dtos.requests.RegisterUserRequest;
import com.dtos.responses.RegisterUserResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public RegisterUserResponse registerUser(RegisterUserRequest registerUserRequest) {
        User user = new User();
        user.setFullName(registerUserRequest.getFullName());
        user.setEmail(registerUserRequest.getEmail());
        user.setPasswordHash(registerUserRequest.getPasswordHash());

        User savedUser = userRepository.save(user)  ;

        return new RegisterUserResponse(savedUser.getId());
    }
}
