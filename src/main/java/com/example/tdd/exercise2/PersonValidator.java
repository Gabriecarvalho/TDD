package com.example.tdd.exercise2;

import java.util.ArrayList;
import java.util.List;

public class PersonValidator {

    public List<String> isValidToInclude(Person person) {
        List<String> errors = new ArrayList<>();

        validateName(person.getName(), errors);
        validateAge(person.getAge(), errors);
        validateEmails(person.getEmails(), errors);

        return errors;
    }

    private void validateName(String name, List<String> errors) {
        if (name == null || !name.matches("^\\p{L}+(?:\\s+\\p{L}+)+$")) {
            errors.add("Nome deve ter ao menos 2 partes e ser composto apenas por letras");
        }
    }

    private void validateAge(int age, List<String> errors) {
        if (age < 1 || age > 200) {
            errors.add("Idade deve estar no intervalo [1, 200]");
        }
    }

    private void validateEmails(List<Email> emails, List<String> errors) {
        if (emails == null || emails.isEmpty()) {
            errors.add("Person deve ter pelo menos um email");
            return;
        }

        for (Email email : emails) {
            if (email == null || !isValidEmail(email.getValue())) {
                errors.add("Email deve estar no formato _____@____._____ com cada parte contendo ao menos um caractere");
            }
        }
    }

    private boolean isValidEmail(String value) {
        if (value == null) {
            return false;
        }

        String[] parts = value.split("@");
        if (parts.length != 2 || parts[0].isBlank() || parts[1].isBlank()) {
            return false;
        }

        String[] domainParts = parts[1].split("\\.");
        if (domainParts.length < 2) {
            return false;
        }

        for (String part : domainParts) {
            if (part.isBlank()) {
                return false;
            }
        }

        return !parts[0].isBlank();
    }
}
