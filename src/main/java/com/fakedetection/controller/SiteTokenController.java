package com.fakedetection.controller;

import com.fakedetection.dto.SaveSiteTokenRequest;
import com.fakedetection.service.SiteTokenService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/site")
public class SiteTokenController {

    private final SiteTokenService siteTokenService;

    public SiteTokenController(
            SiteTokenService siteTokenService
    ) {
        this.siteTokenService = siteTokenService;
    }

    @PostMapping("/api/save-token-user")
    public ResponseEntity<Map<String, String>> saveToken(
            @Valid @RequestBody SaveSiteTokenRequest request
    ) {

        boolean updated =
                siteTokenService.saveToken(request);

        String message = updated
                ? "Token updated successfully"
                : "Token saved successfully";

        return ResponseEntity.ok(
                Map.of("message", message)
        );
    }
}