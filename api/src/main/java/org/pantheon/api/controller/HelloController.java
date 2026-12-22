package org.pantheon.api.controller;

import org.pantheon.api.model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/")
    public ResponseEntity<String> getHello(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok("Hello " + user.getUsername() + "!");
    }
}
