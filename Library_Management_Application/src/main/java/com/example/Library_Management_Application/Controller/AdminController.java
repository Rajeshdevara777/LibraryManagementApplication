package com.example.Library_Management_Application.Controller;

import com.example.Library_Management_Application.DTO.RegisterRequestDTO;
import com.example.Library_Management_Application.Entity.User;
import com.example.Library_Management_Application.Service.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;



@RestController
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired
    private AuthenticationService authenticationServ;

    @PostMapping("/registerAdminUser")
    public User registerAdminUser(@RequestBody RegisterRequestDTO registerRequestDTO) {
        return authenticationServ.registerAdminUser(registerRequestDTO);
    }
}

