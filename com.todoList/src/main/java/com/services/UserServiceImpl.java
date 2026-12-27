package com.services;

import com.data.models.User;
import com.data.repositories.UserRepository;
import com.dtos.requests.RegisterUserRequest;
import com.dtos.responses.RegisterUserResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static com.utils.UserMappers.map;
import static com.utils.UserMappers.mapRegistered;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public RegisterUserResponse registerUser(RegisterUserRequest registerUserRequest) {
        User newUser = map(registerUserRequest);

        User savedUser = userRepository.save(newUser);

        return mapRegistered(savedUser);
    }

}
