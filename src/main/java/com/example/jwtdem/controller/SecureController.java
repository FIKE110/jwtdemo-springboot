package com.example.jwtdem.controller;

import org.springframework.security.core.annotation.CurrentSecurityContext;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/secure")
public class SecureController {

    @GetMapping
    public String hello() {
        return "Hello , you are secure";
    }

    @GetMapping("/user")
    public String user(@CurrentSecurityContext(expression = "authentication.authenticated") Jwt jwt) {
        return jwt.getSubject();
    }
}
