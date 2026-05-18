package com.example.tdd.exercise2;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class PersonValidatorTest {

    private final PersonValidator validator = new PersonValidator();

    @Test
    void shouldReturnNoErrorsForValidPerson() {
        Person person = new Person(
                "Maria Silva",
                30,
                List.of(new Email("maria@empresa.com"))
        );

        assertTrue(validator.isValidToInclude(person).isEmpty());
    }

    @Test
    void shouldReturnErrorWhenNameHasOnlyOnePart() {
        Person person = new Person(
                "Maria",
                30,
                List.of(new Email("maria@empresa.com"))
        );

        assertEquals(List.of("Nome deve ter ao menos 2 partes e ser composto apenas por letras"), validator.isValidToInclude(person));
    }

    @Test
    void shouldReturnErrorWhenNameContainsNonLetters() {
        Person person = new Person(
                "Maria 123",
                30,
                List.of(new Email("maria@empresa.com"))
        );

        assertEquals(List.of("Nome deve ter ao menos 2 partes e ser composto apenas por letras"), validator.isValidToInclude(person));
    }

    @Test
    void shouldReturnErrorWhenAgeIsOutOfRange() {
        Person person = new Person(
                "Maria Silva",
                201,
                List.of(new Email("maria@empresa.com"))
        );

        assertEquals(List.of("Idade deve estar no intervalo [1, 200]"), validator.isValidToInclude(person));
    }

    @Test
    void shouldReturnErrorWhenPersonHasNoEmail() {
        Person person = new Person(
                "Maria Silva",
                30,
                List.of()
        );

        assertEquals(List.of("Person deve ter pelo menos um email"), validator.isValidToInclude(person));
    }

    @Test
    void shouldReturnErrorWhenEmailIsInvalid() {
        Person person = new Person(
                "Maria Silva",
                30,
                List.of(new Email("mariaempresa.com"))
        );

        assertEquals(List.of("Email deve estar no formato _____@____._____ com cada parte contendo ao menos um caractere"), validator.isValidToInclude(person));
    }

    @Test
    void shouldReturnErrorWhenEmailDomainIsIncomplete() {
        Person person = new Person(
                "Maria Silva",
                30,
                List.of(new Email("maria@empresa"))
        );

        assertEquals(List.of("Email deve estar no formato _____@____._____ com cada parte contendo ao menos um caractere"), validator.isValidToInclude(person));
    }
}
