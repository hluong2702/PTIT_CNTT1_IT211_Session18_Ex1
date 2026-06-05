package org.example.ptit_cntt1_it211_session18_ex1.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ptit_cntt1_it211_session18_ex1.model.dto.AuthResponse;
import org.example.ptit_cntt1_it211_session18_ex1.model.dto.LoginRequest;
import org.example.ptit_cntt1_it211_session18_ex1.model.dto.RegisterRequest;
import org.example.ptit_cntt1_it211_session18_ex1.model.dto.UserResponse;
import org.example.ptit_cntt1_it211_session18_ex1.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
