package org.pantheon.api.dto.auth;

public record LoginRequest(String username,
                           String password) {
}
