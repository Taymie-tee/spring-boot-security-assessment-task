package com.abt.akintoye.controller;

import com.abt.akintoye.model.request.LoginRequest;
import com.abt.akintoye.model.response.TokenResponse;
import com.abt.security.config.JwtProperties;
import com.abt.security.jwt.JwtTokenService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Value("${auth.userid}")
    private long userId;
    @Value("${auth.username}")
    private String username;
    @Value("${auth.stored.password}")
    private String storedPassword;
    @Value("${jwt.secret}")
    private String secret;
    @Value("${jwt.expiration.minutes}")
    private long expirationMinutes;

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    private JwtProperties setJwtProperties() {
        JwtProperties jwtProperties = new JwtProperties();
        jwtProperties.setSecret(secret);
        jwtProperties.setExpirationMinutes(expirationMinutes);
        return jwtProperties;
    }

    @PostMapping("/login")
    public TokenResponse login(@RequestBody LoginRequest request) {

        if (!passwordEncoder.matches(request.password(), storedPassword)) {
            throw new BadCredentialsException("Invalid credentials");
        }

        List<String> roles = List.of("STUDENT", "TEACHER", "ADMIN", "MANAGER");
        final JwtTokenService jwtTokenService = new JwtTokenService(setJwtProperties());
        String token = jwtTokenService.generateToken(
                userId, username, roles
        );
        return new TokenResponse(token);
    }
}
