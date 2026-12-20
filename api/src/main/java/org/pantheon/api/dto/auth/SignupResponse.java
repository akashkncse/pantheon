package org.pantheon.api.dto.auth;

import java.time.Instant;


public record SignupResponse(
        String status,
        SignupResponseData data,
        Instant createdAt
) {

}
