package com.orderManagement.system.controller;

import com.orderManagement.system.entity.AuthRequest;
import com.orderManagement.system.entity.userPassword;
import com.orderManagement.system.repo.userDetailsRepo;
import com.orderManagement.system.util.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class AuthController {

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JWTUtil jwtUtil;

    @Autowired
    userDetailsRepo userRepo;

    @Autowired
    PasswordEncoder passwordEncoder;

    // LOGIN API
    @PostMapping("/authenticate")
    public String generateToken(@RequestBody AuthRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        return jwtUtil.JWTToken(request.getUsername());
    }

//    //  REGISTER API
    @PostMapping("/register")
    public String register(@RequestBody userPassword user) {
        Optional<userPassword> existingUser = userRepo.findByUsername(user.getUsername());
        System.out.println(existingUser+"Existing user");
        if(existingUser.isPresent()){
            return "User already exists";
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        if (user.getRole() == null) {
            user.setRole("USER");
        }

        userRepo.save(user);

        userRepo.save(user);

        return "User registered successfully";
    }

}