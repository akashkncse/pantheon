package org.pantheon.api.exception;
import io.jsonwebtoken.JwtException;
import org.pantheon.api.dto.auth.SignupErrorResponse;
import org.pantheon.api.exception.auth.EmailAlreadyExists;
import org.pantheon.api.exception.auth.UsernameAlreadyExists;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.Instant;

@RestControllerAdvice
@Order(100)
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleUnexpected(Exception ex) {
        return ResponseEntity.status(500).body("Internal Server Error");
    }
}
