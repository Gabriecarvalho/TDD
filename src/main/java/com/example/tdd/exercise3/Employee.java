package com.example.tdd.exercise3;

import java.math.BigDecimal;
import java.util.Objects;

public class Employee {

    private final String name;
    private final String email;
    private final BigDecimal baseSalary;
    private final Role role;

    public Employee(String name, String email, BigDecimal baseSalary, Role role) {
        this.name = Objects.requireNonNull(name, "name");
        this.email = Objects.requireNonNull(email, "email");
        this.baseSalary = Objects.requireNonNull(baseSalary, "baseSalary");
        this.role = Objects.requireNonNull(role, "role");
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public BigDecimal getBaseSalary() {
        return baseSalary;
    }

    public Role getRole() {
        return role;
    }
}
