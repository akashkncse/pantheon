package org.pantheon.api.controller;

import lombok.RequiredArgsConstructor;
import org.pantheon.api.dto.auth.LoginRequest;
import org.pantheon.api.dto.auth.LoginResponse;
import org.pantheon.api.dto.auth.SignupRequest;
import org.pantheon.api.dto.auth.SignupResponse;
import org.pantheon.api.exception.EmailAlreadyExists;
import org.pantheon.api.exception.UsernameAlreadyExists;
import org.pantheon.api.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/auth/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        LoginResponse response = userService.login(request);
        return ResponseEntity.status(200).body(response);
    }
    @PostMapping("/auth/signup")
    public ResponseEntity<SignupResponse> signup(@RequestBody  SignupRequest request) {
        SignupResponse response = userService.signup(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
