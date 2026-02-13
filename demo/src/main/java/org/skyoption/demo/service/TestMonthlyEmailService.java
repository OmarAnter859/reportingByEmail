package org.skyoption.demo.service;

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.skyoption.demo.dto.MonthlySummaryDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;


@Service
@RequiredArgsConstructor
@Slf4j
public class TestMonthlyEmailService {

    private final JavaMailSender mailSender;
    private final SpringTemplateEngine templateEngine;
    private final FakeDataService fakeDataService;
    private final EmailTrackingService emailTrackingService;

    @Value("${server.base-url:http://localhost:8082}")
    private String baseUrl;

    public void sendMonthlyTestEmail(String to) {
        MonthlySummaryDto dto = fakeDataService.generateMonthlySummary();

        // ⭐ Log email and get tracking ID
        String emailId = emailTrackingService.logEmailSent(
                to,
                dto.getAccountNumber(),
                "📊 Monthly Trading Summary",
                "MONTHLY"
        );

        //  Build tracking URL properly
        String trackingUrl = baseUrl + "/api/test/track/email-open/" + emailId;

        log.info("🔗 Tracking URL: {}", trackingUrl);

        Context context = new Context();
        context.setVariable("data", dto);
        context.setVariable("emailId", emailId);
        context.setVariable("baseUrl", baseUrl);  //  Pass baseUrl

        String html = templateEngine.process("monthly-summary", context);

        //  Log the generated HTML (for debugging)
        log.debug("📄 Generated HTML contains tracking pixel: {}",
                html.contains(emailId) ? "YES ✅" : "NO ❌");

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(to);
            helper.setSubject("📊 Monthly Trading Summary");
            helper.setText(html, true);
            helper.setFrom("reports@yourcompany.com");

            mailSender.send(message);

            log.info("✅ Email sent successfully to {} with tracking ID: {}", to, emailId);

        } catch (Exception e) {
            log.error("❌ Failed to send email: {}", e.getMessage());
            throw new RuntimeException(e.getMessage());
        }
    }
}