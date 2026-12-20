package org.pantheon.api.exception;

import org.pantheon.api.dto.auth.SignupErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler({EmailAlreadyExists.class, UsernameAlreadyExists.class})
    public ResponseEntity<SignupErrorResponse> handleConflict(Exception ex) {
        SignupErrorResponse response = new SignupErrorResponse(201,
                "Conflict",
                ex.getMessage(),
                Instant.now());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }
}
