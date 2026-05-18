package com.example.tdd.exercise3;

import java.math.BigDecimal;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class SalaryCalculatorTest {

    private final SalaryCalculator calculator = new SalaryCalculator();

    @ParameterizedTest(name = "{0} com salário {1} deve ter líquido {2}")
    @MethodSource("salaryCases")
    void shouldCalculateNetSalaryForEachRole(String name, BigDecimal baseSalary, Role role, BigDecimal expectedNetSalary) {
        Employee employee = new Employee(name, "funcionario@empresa.com", baseSalary, role);

        assertEquals(0, expectedNetSalary.compareTo(calculator.calculateNetSalary(employee)));
    }

    static Stream<Arguments> salaryCases() {
        return Stream.of(
                Arguments.of("Dev alto", new BigDecimal("3000.00"), Role.DESENVOLVEDOR, new BigDecimal("2400.00")),
                Arguments.of("Dev baixo", new BigDecimal("2999.99"), Role.DESENVOLVEDOR, new BigDecimal("2699.99")),
                Arguments.of("DBA alto", new BigDecimal("2000.00"), Role.DBA, new BigDecimal("1500.00")),
                Arguments.of("DBA baixo", new BigDecimal("1999.99"), Role.DBA, new BigDecimal("1699.99")),
                Arguments.of("Testador alto", new BigDecimal("2000.00"), Role.TESTADOR, new BigDecimal("1500.00")),
                Arguments.of("Testador baixo", new BigDecimal("1999.99"), Role.TESTADOR, new BigDecimal("1699.99")),
                Arguments.of("Gerente alto", new BigDecimal("5000.00"), Role.GERENTE, new BigDecimal("3500.00")),
                Arguments.of("Gerente baixo", new BigDecimal("4999.99"), Role.GERENTE, new BigDecimal("3999.99"))
        );
    }
}
