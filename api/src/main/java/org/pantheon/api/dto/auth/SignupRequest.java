package org.pantheon.api.dto.auth;

import lombok.Data;

public record SignupRequest(
        String username,
        String email,
        String password
) {
}
