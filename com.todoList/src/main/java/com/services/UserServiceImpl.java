package com.services;

import com.data.models.User;
import com.data.repositories.UserRepository;
import com.dtos.requests.LoginUserRequest;
import com.dtos.requests.RegisterUserRequest;
import com.dtos.responses.LoginUserResponse;
import com.dtos.responses.RegisterUserResponse;
import com.exceptions.UserRegistrationException;
import com.utils.UserMappers;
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

        if(userRepository.existsByEmail(registerUserRequest.getEmail())){
            throw new UserRegistrationException("email already exists. use another email");
        }
        User newUser = map(registerUserRequest);

        User savedUser = userRepository.save(newUser);

        return mapRegistered(savedUser);
    }



    @Override
    public LoginUserResponse loginUser(LoginUserRequest userRequest) {

        User user = userRepository.findByEmail(userRequest.getEmail()).orElseThrow(() ->
                new UserRegistrationException("Invalid email or password"));

//
//        if (!passwordEncoder.matches(
                userRequest.getPassword(),
                user.getPasswordHash())) {

            throw new RuntimeException("Invalid email or password");
        }
        return UserMappers.mapLoginUser(user);
    }
}
