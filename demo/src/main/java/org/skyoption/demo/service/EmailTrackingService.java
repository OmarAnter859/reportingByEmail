package org.skyoption.demo.service;



import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.skyoption.demo.entities.EmailLog;
import org.skyoption.demo.entities.EmailOpen;
import org.skyoption.demo.repositories.EmailLogRepository;
import org.skyoption.demo.repositories.EmailOpenRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailTrackingService {

    private final EmailLogRepository emailLogRepository;
    private final EmailOpenRepository emailOpenRepository;

    /**
     * Log email sent
     */
    @Transactional
    public String logEmailSent(
            String recipientEmail,
            Long accountNumber,
            String subject,
            String emailType
    ) {
        String emailId = java.util.UUID.randomUUID().toString();

        EmailLog emailLog = EmailLog.builder()
                .emailId(emailId)
                .recipientEmail(recipientEmail)
                .accountNumber(accountNumber)
                .subject(subject)
                .emailType(emailType)
                .sentAt(LocalDateTime.now())
                .status("SENT")
                .openCount(0)
                .build();

        emailLogRepository.save(emailLog);

        log.info("📧 Email logged: {} to {}", emailId, recipientEmail);

        return emailId;
    }

    /**
     * Record email open (FIRST TIME ONLY)
     */
    @Transactional
    public void recordEmailOpen(String emailId, HttpServletRequest request) {
        log.info("🔍 Attempting to track email: {}", emailId);

        Optional<EmailLog> emailLogOpt = emailLogRepository.findByEmailId(emailId);

        if (emailLogOpt.isEmpty()) {
            log.warn("⚠️ Email not found in database: {}", emailId);
            return;
        }

        EmailLog emailLog = emailLogOpt.get();

        // ⭐ Check if already opened
        if (emailLog.getOpenedAt() != null) {
            log.info("ℹ️ Email {} already opened at {}. Ignoring.",
                    emailId, emailLog.getOpenedAt());
            return;  // Exit - don't record again
        }

        // Get IP and User Agent
        String ipAddress = getClientIp(request);
        String userAgent = request.getHeader("User-Agent");

        log.info("📍 IP: {}, User-Agent: {}", ipAddress, userAgent);

        // ⭐ Update email log (FIRST TIME ONLY)
        emailLog.setOpenedAt(LocalDateTime.now());
        emailLog.setStatus("OPENED");
        emailLog.setUserAgent(userAgent);
        emailLog.setOpenCount(1);  // Always 1 for first open only
        emailLogRepository.save(emailLog);

        // ⭐ Record in email_opens table (FIRST TIME ONLY)
        EmailOpen emailOpen = EmailOpen.builder()
                .emailId(emailId)
                .openedAt(LocalDateTime.now())
                .userAgent(userAgent)
                .build();

        emailOpenRepository.save(emailOpen);

        log.info("✅ Email opened for FIRST TIME: {} at {}",
                emailId, emailLog.getOpenedAt());
    }

    /**
     * Get client IP address
     */
    private String getClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("X-Real-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }

        // If X-Forwarded-For contains multiple IPs, take the first one
        if (ip != null && ip.contains(",")) {
            ip = ip.split(",")[0].trim();
        }

        return ip;
    }
}