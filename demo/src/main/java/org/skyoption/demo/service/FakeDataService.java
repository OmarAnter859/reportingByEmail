package org.skyoption.demo.service;

import org.skyoption.demo.dto.MonthlySummaryDto;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class FakeDataService {


    public MonthlySummaryDto generateMonthlySummary() {
        return MonthlySummaryDto.builder()
                .accountName("omar anter")
                .accountNumber(10005L)
                .totalTrades(new BigDecimal("125"))
                .totalProfitLoss(new BigDecimal("2450.75"))
                .totalDeposits(new BigDecimal("50000"))
                .totalWithdrawals(new BigDecimal("10000"))
                .netBalance(new BigDecimal("42450.75"))
                .build();
    }
}
