package org.skyoption.demo.service;

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.skyoption.demo.dto.MonthlySummaryDto;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

@Service
@RequiredArgsConstructor
public class TestMonthlyEmailService {


    private final JavaMailSender mailSender;
    private final SpringTemplateEngine templateEngine;
    private final FakeDataService fakeDataService;


    public void sendMonthlyTestEmail(String to) {
        MonthlySummaryDto dto = fakeDataService.generateMonthlySummary();


        Context context = new Context();
        context.setVariable("data", dto);


        String html = templateEngine.process("monthly-summary", context);


        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");


            helper.setTo(to);
            helper.setSubject("📊 Monthly Trading Summary");
            helper.setText(html, true);


            mailSender.send(message);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
