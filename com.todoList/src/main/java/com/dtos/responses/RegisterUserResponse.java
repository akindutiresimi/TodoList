package com.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@AllArgsConstructor
public class RegisterUserResponse {

    @Id
    private Long id;

}
