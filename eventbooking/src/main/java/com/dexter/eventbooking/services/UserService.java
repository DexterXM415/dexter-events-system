package com.dexter.eventbooking.services;

import com.dexter.eventbooking.dtos.LoginDto;
import com.dexter.eventbooking.dtos.RegisterDto;
import com.dexter.eventbooking.models.User;
import com.dexter.eventbooking.repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(RegisterDto registerDto) {
        Optional<User> existingUser = userRepository.findByEmail(registerDto.getEmail());
        if (existingUser.isPresent()) {
            throw new RuntimeException("A user with this email already exists!");
        }

        User newUser = new User();
        newUser.setFullName(registerDto.getFullName());
        newUser.setEmail(registerDto.getEmail());
        newUser.setPassword(passwordEncoder.encode(registerDto.getPassword()));
        newUser.setRole("USER");

        return userRepository.save(newUser);
    }

    // --- NEW LOGIN LOGIC ---
    public User authenticate(LoginDto loginDto) {
        // 1. Find the user by email
        User user = userRepository.findByEmail(loginDto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found with this email!"));

        // 2. Check if the provided password matches the database hash
        if (!passwordEncoder.matches(loginDto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password!");
        }

        return user;
    }
}