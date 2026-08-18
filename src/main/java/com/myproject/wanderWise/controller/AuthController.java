package com.myproject.wanderWise.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.myproject.wanderWise.service.AuthService;
import com.myproject.wanderWise.dto.RegisterRequest;
import org.springframework.web.bind.annotation.RequestBody; 
import jakarta.validation.Valid;
import com.myproject.wanderWise.dto.loginRequest;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;   

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public void register(@Valid @RequestBody RegisterRequest request) {
        authService.register(request);
    }

    @PostMapping("/login")
    public String login(@Valid @RequestBody loginRequest request) {
            System.out.println("LOGIN CONTROLLER REACHED");
    return authService.login(request);
    }

}
