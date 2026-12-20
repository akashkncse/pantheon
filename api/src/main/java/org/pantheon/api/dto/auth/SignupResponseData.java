package org.pantheon.api.dto.auth;

public record SignupResponseData(
        String email,
        String username
) {
}
