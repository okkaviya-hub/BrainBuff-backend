package com.example.demo.service;

import java.time.LocalDateTime;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.AuthRequestDto;
import com.example.demo.dto.AuthResponseDto;
import com.example.demo.dto.RegisterDto;
import com.example.demo.entity.SystemUser;
import com.example.demo.exception.CustomUserDetailService;
import com.example.demo.exception.JwtUtil;
import com.example.demo.repository.SystemUserRepository;

@Service
public class AuthService {

    private final SystemUserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final CustomUserDetailService customUserDetailService;

    public AuthService(SystemUserRepository repository,
                       PasswordEncoder passwordEncoder,
                       JwtUtil jwtUtil,
                       CustomUserDetailService customUserDetailService) {

        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.customUserDetailService = customUserDetailService;
    }

    // Register
    public AuthResponseDto register(RegisterDto request) {

        SystemUser user = new SystemUser();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        user.setCreatedAt(LocalDateTime.now());

        repository.save(user);

        UserDetails userDetails =
                customUserDetailService.loadUserByUsername(user.getUsername());

        String token = jwtUtil.generateToken(userDetails);

        AuthResponseDto response = new AuthResponseDto();
        response.setUserId(user.getId());
        response.setUsername(user.getUsername());
        response.setRole(user.getRole());
        response.setToken(token);

        return response;
    }

    // Login
    public AuthResponseDto login(AuthRequestDto request) {

        SystemUser user = repository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid username"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        UserDetails userDetails =
                customUserDetailService.loadUserByUsername(user.getUsername());

        String token = jwtUtil.generateToken(userDetails);

        AuthResponseDto response = new AuthResponseDto();
        response.setUserId(user.getId());
        response.setUsername(user.getUsername());
        response.setRole(user.getRole());
        response.setToken(token);

        return response;
    }

}