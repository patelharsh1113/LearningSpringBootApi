package com.example.LearningSpringBootApi.controller;

import com.example.LearningSpringBootApi.dto.LoginRequest;
import com.example.LearningSpringBootApi.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    AuthController(AuthenticationManager authenticationManager, JwtService jwtService, JwtService jwtService1) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService1;
    }

    @PostMapping("/auth/login")
    public String login(@RequestBody LoginRequest request) {
        // Check the submitted username and password against the configured UserDetailsService.
        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getUsername(),
                                request.getPassword()
                        )
                );

        // Return a signed token that the client can send as "Authorization: Bearer <token>".
        String token = jwtService.generateToken(authentication.getName());
        return "Successfully authenticated: " + token;
    }



}
