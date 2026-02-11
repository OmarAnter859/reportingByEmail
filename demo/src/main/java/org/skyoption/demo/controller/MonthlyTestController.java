package org.skyoption.demo.controller;

import lombok.RequiredArgsConstructor;
import org.skyoption.demo.service.TestMonthlyEmailService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
@RequiredArgsConstructor
public class MonthlyTestController {


    private final TestMonthlyEmailService emailService;


    @PostMapping("/monthly")
    public String sendTest(@RequestParam String email) {
        emailService.sendMonthlyTestEmail(email);
        return "Monthly test email sent";
    }
}
