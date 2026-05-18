package com.example.tdd.exercise2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Person {

    private final String name;
    private final int age;
    private final List<Email> emails;

    public Person(String name, int age, List<Email> emails) {
        this.name = Objects.requireNonNull(name, "name");
        this.age = age;
        this.emails = new ArrayList<>(Objects.requireNonNull(emails, "emails"));
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public List<Email> getEmails() {
        return Collections.unmodifiableList(emails);
    }
}
