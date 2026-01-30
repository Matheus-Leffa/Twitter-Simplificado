package com.matheusleffa.springsecurity.controller;

import com.matheusleffa.springsecurity.dtos.LoginRequestDTO;
import com.matheusleffa.springsecurity.dtos.LoginResponseDTO;
import com.matheusleffa.springsecurity.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class TokenController {

    private final AuthService authService;

    public TokenController(AuthService authService) {
        this.authService = authService;
    }


    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO) {

        return ResponseEntity.ok(authService.login(loginRequestDTO));
    }
}
