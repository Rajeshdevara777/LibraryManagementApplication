package com.example.Library_Management_Application.DTO;

import lombok.Builder;
import lombok.Data;
@Data
@Builder
public class LoginRequestDTO {

    private String username;
    private String password;
}
