package org.skyoption.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MonthlySummaryDto {
    private String accountName;
    private Long accountNumber;
    private BigDecimal totalTrades;
    private BigDecimal totalProfitLoss;
    private BigDecimal totalDeposits;
    private BigDecimal totalWithdrawals;
    private BigDecimal netBalance;
}
