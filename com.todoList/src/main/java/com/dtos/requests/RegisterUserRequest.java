package com.dtos.requests;

import lombok.Data;

@Data
public class RegisterUserRequest {
    private String fullName;
    private String email;
    private String passwordHash;

}
