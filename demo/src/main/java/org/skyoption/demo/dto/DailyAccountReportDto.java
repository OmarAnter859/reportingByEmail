package org.skyoption.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DailyAccountReportDto {
    private String clientName;
    private String accountNumber;
    private double balance;
    private double equity;
    private double deposit;
    private double withdrawal;
    private double profit;
}