package com.example.tdd.exercise2;

import java.util.Objects;

public class Email {

    private final String value;

    public Email(String value) {
        this.value = Objects.requireNonNull(value, "value");
    }

    public String getValue() {
        return value;
    }
}
