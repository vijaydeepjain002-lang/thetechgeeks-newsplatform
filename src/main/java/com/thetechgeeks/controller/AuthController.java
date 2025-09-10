package com.thetechgeeks.controller;

import com.thetechgeeks.DTO.LoginRequest;
import com.thetechgeeks.DTO.SignupRequest;
import com.thetechgeeks.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupRequest req) {
        String token = authService.signup(req);
        return ResponseEntity.ok(Map.of("token", token));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        String token = authService.login(req);
        return ResponseEntity.ok(Map.of("token", token));
    }
    @GetMapping("/username-available/{username}")
    public ResponseEntity username_available(@PathVariable String username)
    {
        if(authService.username_available(username))
        {
            return ResponseEntity.ok("This Username is already present");
        }
        return ResponseEntity.ok(("This Username is not present"));
    }

}
