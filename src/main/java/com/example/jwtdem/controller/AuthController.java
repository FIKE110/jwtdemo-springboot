package com.example.jwtdem.controller;


import com.example.jwtdem.request.LoginRequest;
import com.example.jwtdem.response.LoginResponse;
import com.example.jwtdem.service.TokenService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {


    private final TokenService tokenService;
    private final AuthenticationManager authenticationManager;

    public AuthController(TokenService tokenService, AuthenticationManager authenticationManager) {
        this.tokenService = tokenService;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        var auth=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                loginRequest.username(),loginRequest.password()
        ));
        return ResponseEntity.ok(new LoginResponse(tokenService.generateToken(auth)));
    }
}
