# Exercício TDD

Projeto Java com JUnit 5 e TDD

## Pré-requisitos

- Java 17 ou superior
- Maven 3.9+ ou compatível

## Build

```bash
mvn clean compile
```

## Execução dos testes

```bash
mvn test
```

## Relatório de cobertura

Gere os testes e o relatório de cobertura com:

```bash
mvn clean verify
```

O relatório HTML do JaCoCo fica em:

```text
target/site/jacoco/index.html
```

## Evidências de cobertura por exercício

### Exercício 1 - Triângulo
- Classe coberta: `src/main/java/com/example/tdd/exercise1/TriangleClassifier.java`
- Testes cobrem triângulo escaleno, isósceles, equilátero, entradas com zero, negativas e combinações em que a condição de existência do triângulo falha.
- Arquivo de testes: `src/test/java/com/example/tdd/exercise1/TriangleClassifierTest.java`
![Evidencia de cobertura](/imagens/ex1nadalete.png)

### Exercício 2 - Validação de Person
- Classes cobertas: `src/main/java/com/example/tdd/exercise2/PersonValidator.java`, `Person.java`, `Email.java`
- Testes cobrem nome inválido, idade fora do intervalo, ausência de email, email em formato inválido e caso válido.
- Arquivo de testes: `src/test/java/com/example/tdd/exercise2/PersonValidatorTest.java`
![Evidencia de cobertura](/imagens/ex2nadalete.png)

### Exercício 3 - Calculadora de salário
- Classe coberta: `src/main/java/com/example/tdd/exercise3/SalaryCalculator.java`
- Testes cobrem todas as regras de desconto por cargo e os dois limiares de salário por cargo.
- Arquivo de testes: `src/test/java/com/example/tdd/exercise3/SalaryCalculatorTest.java`
![Evidencia de cobertura](/imagens/ex3nadalete.png)
