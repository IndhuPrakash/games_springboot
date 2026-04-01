package com.example.games.controllers;

import com.example.games.dto.UserRes;
import com.example.games.model.Users;
import com.example.games.services.LoginService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class LoginController {

    @Autowired
    public LoginService loginService;

    @PostMapping("/login")
    public ResponseEntity<UserRes> login(@RequestBody Users request) {
        UserRes user = loginService.getUserByIdAndPassword(request.getId(), request.getPassword());
        if (user != null && user.getId() != null && !user.getId().isEmpty()) {
            return ResponseEntity.status(HttpStatus.OK).body(user);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new UserRes());
        }
    }
    @GetMapping("/api/user/profile")
    public ResponseEntity<?> getProfile(HttpServletRequest request) {
        // The JwtAuthenticationFilter sets the "userId" attribute when token is valid
        String userId = (String) request.getAttribute("userId");

        if (userId == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Unauthorized - Missing or invalid token");
        }

        String token = null;
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7); // remove "Bearer "
        }
        // Return only the token
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("token", token));
    }
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody Users request) {
        Users getRes = loginService.getUser(request.getId());
        if(getRes==null || getRes.getId()==null || getRes.getId().isEmpty()) {
            Users postRes = loginService.register(request);
            if (postRes != null && postRes.getId() != null && !postRes.getId().isEmpty()) {
                return ResponseEntity.status(HttpStatus.CREATED).body("Create Successfully");
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Failed");
            }
        }else {
            return ResponseEntity.status(HttpStatus.ALREADY_REPORTED).body("User Already created");
        }
    }
}
