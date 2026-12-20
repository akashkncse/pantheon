package org.pantheon.api;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.pantheon.api.model.User;
import org.pantheon.api.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.Instant;

@SpringBootTest
class ApiApplicationTests {
    static {
        java.util.TimeZone.setDefault(java.util.TimeZone.getTimeZone("Asia/Kolkata"));
    }
    @Autowired
    private JwtService jwtService;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Test
    void testJwtGenerationAndExtraction() {
        User user = new User(
                4L,
                "Jhin",
                "Jhin@League.com",
                Instant.now(),
                passwordEncoder.encode("jhin")
                );

        String token = jwtService.generateAccessToken(user);
        System.out.println("Generated Token:- " + token);
        Assertions.assertNotNull(token);
        Assertions.assertFalse(token.isEmpty());

        Long userId = jwtService.getUserIdFromToken(token);
        System.out.println(userId);
        Assertions.assertEquals(user.getId(), userId);
    }

}
