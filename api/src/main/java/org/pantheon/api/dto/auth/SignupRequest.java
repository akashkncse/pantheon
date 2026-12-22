package org.pantheon.api.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

public record SignupRequest(
        @NotBlank(message="Username cannot be empty")
        @Size(min = 4, max = 20, message = "Username should be between 4 to 20 characters")
        String username,
        @NotBlank(message = "Email cannot be empty")
        @Email
        String email,
        @NotBlank(message = "Password cannot be empty")
        @Size(min = 8, message = "Password must consist of at least 8 characters")
        String password
) {
}
