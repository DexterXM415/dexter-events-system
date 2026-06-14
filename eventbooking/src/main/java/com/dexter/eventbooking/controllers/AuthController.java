package com.dexter.eventbooking.controllers;

import com.dexter.eventbooking.dtos.LoginDto;
import com.dexter.eventbooking.dtos.RegisterDto;
import com.dexter.eventbooking.models.User;
import com.dexter.eventbooking.security.JwtUtil;
import com.dexter.eventbooking.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    public AuthController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterDto registerDto) {
        try {
            userService.registerUser(registerDto);
            return ResponseEntity.ok("User registered successfully!");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDto loginDto) {
        try {
            User authenticatedUser = userService.authenticate(loginDto);
            String token = jwtUtil.generateToken(authenticatedUser.getEmail());
            
            return ResponseEntity.ok(Map.of(
                    "message", "Login successful!",
                    "token", token,
                    "userId", authenticatedUser.getId()
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}