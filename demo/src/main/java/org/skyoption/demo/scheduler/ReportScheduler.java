package org.skyoption.demo.scheduler;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@EnableScheduling
@Component
@RequiredArgsConstructor
public class ReportScheduler {

//
//    private final ReportService reportService;
//
//
//    // daily 12:05 AM
//    @Scheduled(cron = "0 5 0 * * *")
//    public void sendDailyReports() {
//        reportService.sendDailyReports();
//    }
//
//
//    // monthly (1st day of month 00:10)
//    @Scheduled(cron = "0 10 0 1 * *")
//    public void sendMonthlyReports() {
//        reportService.sendMonthlyReports();
//    }
}
