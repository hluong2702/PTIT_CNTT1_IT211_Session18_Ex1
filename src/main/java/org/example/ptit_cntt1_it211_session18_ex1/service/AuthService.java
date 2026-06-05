package org.example.ptit_cntt1_it211_session18_ex1.service;

import lombok.RequiredArgsConstructor;
import org.example.ptit_cntt1_it211_session18_ex1.model.dto.AuthResponse;
import org.example.ptit_cntt1_it211_session18_ex1.model.dto.LoginRequest;
import org.example.ptit_cntt1_it211_session18_ex1.model.dto.RegisterRequest;
import org.example.ptit_cntt1_it211_session18_ex1.model.dto.UserResponse;
import org.example.ptit_cntt1_it211_session18_ex1.model.entity.User;
import org.example.ptit_cntt1_it211_session18_ex1.repository.UserRepository;
import org.example.ptit_cntt1_it211_session18_ex1.sercurity.jwt.JwtService;
import org.example.ptit_cntt1_it211_session18_ex1.sercurity.principal.UserPrincipal;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private static final String DEFAULT_ROLE = "ROLE_USER";

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Transactional
    public UserResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        User user = User.builder()
                .phone(request.getPhone())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole() == null || request.getRole().isBlank() ? DEFAULT_ROLE : request.getRole())
                .build();

        return UserResponse.from(userRepository.save(user));
    }

    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        UserPrincipal principal = (UserPrincipal) authentication.getPrincipal();

        return new AuthResponse(
                jwtService.generateAccessToken(principal),
                jwtService.generateRefreshToken(principal),
                "Bearer"
        );
    }
}
