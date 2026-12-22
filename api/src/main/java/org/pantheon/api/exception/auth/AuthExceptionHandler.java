package org.pantheon.api.exception.auth;

import io.jsonwebtoken.JwtException;
import org.pantheon.api.dto.auth.SignupErrorResponse;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
@Order(1)
public class AuthExceptionHandler {
    @ExceptionHandler({EmailAlreadyExists.class, UsernameAlreadyExists.class})
    public ResponseEntity<SignupErrorResponse> handleConflict(Exception ex) {
        SignupErrorResponse response = new SignupErrorResponse(
                201,
                "Conflict",
                ex.getMessage(),
                Instant.now());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }
    @ExceptionHandler(JwtException.class)
    public ResponseEntity<String> handleJwtException(JwtException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid");
    }
}
