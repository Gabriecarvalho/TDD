package com.example.tdd.exercise3;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class SalaryCalculator {

    public BigDecimal calculateNetSalary(Employee employee) {
        BigDecimal discountRate = determineDiscountRate(employee.getRole(), employee.getBaseSalary());
        BigDecimal discountAmount = employee.getBaseSalary().multiply(discountRate);
        return employee.getBaseSalary().subtract(discountAmount).setScale(2, RoundingMode.HALF_UP);
    }

    private BigDecimal determineDiscountRate(Role role, BigDecimal salary) {
        return switch (role) {
            case DESENVOLVEDOR -> salary.compareTo(new BigDecimal("3000.00")) >= 0
                    ? new BigDecimal("0.20")
                    : new BigDecimal("0.10");
            case DBA, TESTADOR -> salary.compareTo(new BigDecimal("2000.00")) >= 0
                    ? new BigDecimal("0.25")
                    : new BigDecimal("0.15");
            case GERENTE -> salary.compareTo(new BigDecimal("5000.00")) >= 0
                    ? new BigDecimal("0.30")
                    : new BigDecimal("0.20");
        };
    }
}
