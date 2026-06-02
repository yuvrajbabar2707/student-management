package com.adhiandjava.controller;

import com.adhiandjava.dto.LoginRequest;
import com.adhiandjava.entity.User;
import com.adhiandjava.repository.UserRepo;
import com.adhiandjava.service.UserAuthService;
import com.adhiandjava.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class UserController {

    @Autowired
    UserRepo userRepo;

    @Autowired
    BCryptPasswordEncoder passwordEncoder;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    UserAuthService userAuthService;

    @Autowired
    JwtUtil jwtUtil;

    // ==================== REGISTER ====================
    @PostMapping("/userRegister")
    public ResponseEntity<User> registerUser(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        if (user.getUsername().equals("yuvi") || user.getUsername().equals("yuvraj babar")) {
            user.setRole("ADMIN");
        } else {
            user.setRole("USER");
        }

        userRepo.save(user);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    // ==================== LOGIN → JWT TOKEN MILEL ====================
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody LoginRequest loginRequest) {
        try {
            // 1. Username/password verify 
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()
                    )
            );

            // 2. UserDetails fetch 
            UserDetails userDetails = userAuthService.loadUserByUsername(loginRequest.getUsername());

            // 3. JWT Token generate 
            String token = jwtUtil.generateToken(userDetails);

            // 4. Token return
            Map<String, String> response = new HashMap<>();
            response.put("token", token);
            response.put("message", "Login successful!");
            response.put("username", loginRequest.getUsername());

            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (BadCredentialsException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Invalid username or password!");
            return new ResponseEntity<>(error, HttpStatus.UNAUTHORIZED);
        }
    }
}
