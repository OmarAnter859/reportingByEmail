package org.skyoption.demo.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.skyoption.demo.service.EmailTrackingService;
import org.skyoption.demo.service.TestMonthlyEmailService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/test")
@RequiredArgsConstructor
@Slf4j
public class MonthlyTestController {

    private final TestMonthlyEmailService emailService;
    private final EmailTrackingService emailTrackingService;

    @PostMapping("/monthly")
    public ResponseEntity<Map<String, String>> sendTest(@RequestParam String email) {
        try {
            emailService.sendMonthlyTestEmail(email);

            Map<String, String> response = new HashMap<>();
            response.put("message", "Monthly test email sent successfully");
            response.put("recipient", email);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            log.error("❌ Error sending email: {}", e.getMessage(), e);

            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());

            return ResponseEntity.status(500).body(error);
        }
    }

    @GetMapping("/track/email-open/{emailId}")
    public ResponseEntity<byte[]> trackEmailOpen(
            @PathVariable String emailId,
            HttpServletRequest request
    ) {
        log.info("🔔 Tracking request received for email: {}", emailId);
        log.info("📍 Request from IP: {}", request.getRemoteAddr());
        log.info("🌐 User-Agent: {}", request.getHeader("User-Agent"));

        try {
            // ⭐ Record email open
            emailTrackingService.recordEmailOpen(emailId, request);

        } catch (Exception e) {
            log.error("❌ Error tracking email open: {}", e.getMessage(), e);
        }

        // ⭐ ALWAYS return pixel (even if tracking fails)
        byte[] pixel = Base64.getDecoder().decode(
                "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAADUlEQVR42mNk+M9QDwADhgGAWjR9awAAAABJRU5ErkJggg=="
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.IMAGE_PNG);
        headers.setCacheControl("no-cache, no-store, must-revalidate");
        headers.setPragma("no-cache");
        headers.setExpires(0);

        return new ResponseEntity<>(pixel, headers, HttpStatus.OK);
    }
}
