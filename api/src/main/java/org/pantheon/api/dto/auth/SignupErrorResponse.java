package org.pantheon.api.dto.auth;

import java.time.Instant;

public record SignupErrorResponse(
        int status,
        String error,
        String message,
        Instant time
) {
}
