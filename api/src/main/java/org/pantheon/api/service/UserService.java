package org.pantheon.api.service;

import lombok.RequiredArgsConstructor;
import org.pantheon.api.dto.auth.*;
import org.pantheon.api.exception.auth.EmailAlreadyExists;
import org.pantheon.api.exception.auth.UsernameAlreadyExists;
import org.pantheon.api.model.User;
import org.pantheon.api.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public User getUserFromId(Long userId) {
        Optional<User> user = userRepository.findById(userId);
        return user.orElse(null);
    }

    public SignupResponse signup(SignupRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new EmailAlreadyExists("Email Already Exists!");
        }
        if (userRepository.existsByUsername(request.username())) {
            throw new UsernameAlreadyExists("Username Already Exists!");
        }
        User user = new User();
        user.setUsername(request.username());
        user.setEmail(request.email());
        user.setPasswordHash(passwordEncoder.encode(request.password()));
        User createdUser = userRepository.save(user);
        SignupResponseData signupResponseData = new SignupResponseData(
                createdUser.getEmail(),
                createdUser.getUsername()
        );
        SignupResponse signupResponse = new SignupResponse(
                "success",
                signupResponseData,
                Instant.now()
        );
        return signupResponse;
    }

    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.username());
        if (passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            String token = jwtService.generateAccessToken(user);
            System.out.println(token);
            return new LoginResponse(token);
        } else {
            System.out.println("Wrong");
        }
        return null;
    }
}
