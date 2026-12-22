package org.pantheon.api.controller;

import lombok.RequiredArgsConstructor;
import org.pantheon.api.dto.org.OrgCreationRequest;
import org.pantheon.api.dto.org.OrgCreationResponse;
import org.pantheon.api.model.User;
import org.pantheon.api.service.OrgService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class OrgController {

    private final OrgService orgService;

    @PostMapping("/org")
    public ResponseEntity<OrgCreationResponse> createOrganization(
            @AuthenticationPrincipal User user,
            @RequestBody OrgCreationRequest request
            ) {
        OrgCreationResponse response = orgService.createOrganization(request, user);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
