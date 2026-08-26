package com.ecommerce.backend.services;

import com.ecommerce.backend.dto.LoginRequest;
import com.ecommerce.backend.dto.LoginResponse;
import com.ecommerce.backend.dto.RegisterRequest;
import com.ecommerce.backend.dto.UserResponse;
import com.ecommerce.backend.exception.InvalidCredentialException;
import com.ecommerce.backend.model.Role;
import com.ecommerce.backend.model.User;
import com.ecommerce.backend.repository.UserRepository;
import com.ecommerce.backend.security.JwtService;

import lombok.RequiredArgsConstructor;

import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    public User register(RegisterRequest request){
        if(userRepository.existsByEmail(request.getEmail())){
         throw new RuntimeException("Email already exists");
        }
        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .roles(Set.of(Role.CUSTOMER))
                .enabled(true)
                .emailVerified(false)
                .build();
        return userRepository.save(user);
    }
    public LoginResponse login(LoginRequest request){
        User user = userRepository.findByEmail(request.getEmail())
        .orElseThrow(()-> new InvalidCredentialException("Invalid email address "));
        if(!passwordEncoder.matches(request.getPassword(),user.getPassword())){
            throw new InvalidCredentialException("Invalid  password");
        }
         String token = jwtService.generateToken(user.getEmail());

        UserResponse userResponse = UserResponse.builder()
        .id(user.getId())
        .firstName(user.getFirstName())
        .lastName(user.getLastName())
        .email(user.getEmail())
        .roles(user.getRoles())
        .build();
        
        return LoginResponse.builder()
        .token(token)
        .user(userResponse)
        .build();
    }
}
