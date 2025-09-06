package com.example.Library_Management_Application.Controller;

import com.example.Library_Management_Application.DTO.LoginRequestDTO;
import com.example.Library_Management_Application.DTO.LoginResponseDTO;
import com.example.Library_Management_Application.DTO.RegisterRequestDTO;
import com.example.Library_Management_Application.Entity.User;
import com.example.Library_Management_Application.Service.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class AuthController {

    @Autowired
    private AuthenticationService authenticationServ;

    @PostMapping("/registerNormalUser")
    public User registerNormalUser(@RequestBody RegisterRequestDTO registerRequestDTO){
        return authenticationServ.registerNormalUser(registerRequestDTO);
    }
    //registering the normal user from the registerRequestDTO then after it goes to loginResponse for login it goes to
    //loginRequestDto

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody LoginRequestDTO loginRequestDTO){
        return authenticationServ.login(loginRequestDTO);
    }
}

