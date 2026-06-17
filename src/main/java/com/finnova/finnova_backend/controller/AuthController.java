package com.finnova.finnova_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.finnova.finnova_backend.dto.LoginRequest;
import com.finnova.finnova_backend.dto.LoginResponse;
import com.finnova.finnova_backend.security.JwtService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtService jwtService;

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request) {

        String token =
                jwtService.generateToken(
                        request.getUsername());

        LoginResponse response = new LoginResponse();
        response.setToken(token);
        return response;
        }
}