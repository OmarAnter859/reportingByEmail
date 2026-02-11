//package org.skyoption.demo.service;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//public class ReportService {
//    private final EmailService emailService;
//    private final AccountRepository accountRepository;
//
//
//    public void sendDailyReports() {
//        List<Account> accounts = accountRepository.findAll();
//
//
//        for (Account acc : accounts) {
//            DailyAccountReportDto dto = buildDaily(acc);
//
//
//            Map<String, Object> data = new HashMap<>();
//            data.put("report", dto);
//
//
//            emailService.sendHtmlEmail(
//                    acc.getEmail(),
//                    "Daily Account Performance",
//                    "daily-report",
//                    data
//            );
//        }
//    }
//
//
//    public void sendMonthlyReports() {
//        List<Account> accounts = accountRepository.findAll();
//
//
//        for (Account acc : accounts) {
//            MonthlySummaryDto dto = buildMonthly(acc);
//
//
//            Map<String, Object> data = new HashMap<>();
//            data.put("summary", dto);
//
//
//            emailService.sendHtmlEmail(
//                    acc.getEmail(),
//                    "Monthly Trading Summary",
//                    "monthly-report",
//                    data
//            );
//        }
//    }
//
//
//    private DailyAccountReportDto buildDaily(Account acc) {
//        return new DailyAccountReportDto(
//                acc.getFullName(),
//                acc.getNumber(),
//                1200,
//                1300,
//                500,
//                200,
//                150
//        );
//    }
//
//
//    private MonthlySummaryDto buildMonthly(Account acc) {
//        return new MonthlySummaryDto(
//                acc.getFullName(),
//                120,
//                5000,
//                3200,
//                1800
//        );
//    }
//}
