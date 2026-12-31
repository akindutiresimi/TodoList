package com.dtos.responses;

import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class LoginUserResponse {
    private String fullName;
    private String email;
    private String token;
    @Id
    private String id;
}
