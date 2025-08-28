package com.crio.rent_read.service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import com.crio.rent_read.dtos.AuthResponse;
import com.crio.rent_read.dtos.LoginRequest;
import com.crio.rent_read.dtos.SignUpRequest;
import com.crio.rent_read.entity.User;
import com.crio.rent_read.enums.Role;
import com.crio.rent_read.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // BCrypt
    @Autowired
    private final AuthenticationManager authenticationManager;

    public AuthResponse signup(@Valid SignUpRequest signUpRequest) {
        if(userRepository.existsByEmail(signUpRequest.getEmail())){
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already exists");
        }
        User user = User.builder()
        .email(signUpRequest.getEmail())
        .password(passwordEncoder.encode(signUpRequest.getPassword()))
        .firstName(signUpRequest.getFirstName())
        .lastName(signUpRequest.getLastName())
        .role(signUpRequest.getRole() != null ? signUpRequest.getRole() : Role.USER).build();

        userRepository.save(user);
        return AuthResponse.builder()
                    .id(user.getId())
                    .firstName(user.getFirstName())
                    .lastName(user.getLastName())
                    .email(user.getEmail())
                    .role(user.getRole())
                    .build();
    }
 
    public AuthResponse login(@Valid LoginRequest loginRequest) {
        try{
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));
        }catch(AuthenticationException e){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid email or password");
        }
        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED,"User not found"));

        
        return AuthResponse.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }
    
}
