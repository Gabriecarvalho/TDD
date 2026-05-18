package com.example.tdd.exercise1;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class TriangleClassifierTest {

    private final TriangleClassifier classifier = new TriangleClassifier();

    @Test
    @DisplayName("Triângulo escaleno válido")
    void shouldClassifyValidScaleneTriangle() {
        assertEquals(TriangleType.SCALENE, classifier.classify(3, 4, 5));
    }

    @ParameterizedTest(name = "Triângulo isósceles válido com lados {0}, {1}, {2}")
    @MethodSource("validIsoscelesTriangles")
    void shouldClassifyValidIsoscelesTriangles(int sideA, int sideB, int sideC) {
        assertEquals(TriangleType.ISOSCELES, classifier.classify(sideA, sideB, sideC));
    }

    static Stream<Arguments> validIsoscelesTriangles() {
        return Stream.of(
                Arguments.of(3, 3, 2),
                Arguments.of(3, 2, 3),
                Arguments.of(2, 3, 3)
        );
    }

    @Test
    @DisplayName("Triângulo equilátero válido")
    void shouldClassifyValidEquilateralTriangle() {
        assertEquals(TriangleType.EQUILATERAL, classifier.classify(3, 3, 3));
    }

    @Test
    @DisplayName("Um valor zero")
    void shouldRejectTriangleWithZeroValue() {
        assertEquals(TriangleType.INVALID, classifier.classify(0, 3, 4));
    }

    @Test
    @DisplayName("Um valor negativo")
    void shouldRejectTriangleWithNegativeValue() {
        assertEquals(TriangleType.INVALID, classifier.classify(-1, 3, 4));
    }

    @ParameterizedTest(name = "Soma de 2 lados igual ao terceiro lado - permutação {0}, {1}, {2}")
    @MethodSource("triangleEqualityPermutations")
    void shouldRejectTrianglesWhereTwoSidesEqualThirdSide(int sideA, int sideB, int sideC) {
        assertEquals(TriangleType.INVALID, classifier.classify(sideA, sideB, sideC));
    }

    static Stream<Arguments> triangleEqualityPermutations() {
        return Stream.of(
                Arguments.of(1, 2, 3),
                Arguments.of(1, 3, 2),
                Arguments.of(2, 1, 3),
                Arguments.of(2, 3, 1),
                Arguments.of(3, 1, 2),
                Arguments.of(3, 2, 1)
        );
    }

    @ParameterizedTest(name = "Soma de 2 lados menor que o terceiro lado - permutação {0}, {1}, {2}")
    @MethodSource("triangleLessThanPermutations")
    void shouldRejectTrianglesWhereTwoSidesAreLessThanThirdSide(int sideA, int sideB, int sideC) {
        assertEquals(TriangleType.INVALID, classifier.classify(sideA, sideB, sideC));
    }

    static Stream<Arguments> triangleLessThanPermutations() {
        return Stream.of(
                Arguments.of(1, 1, 3),
                Arguments.of(1, 3, 1),
                Arguments.of(3, 1, 1),
                Arguments.of(2, 2, 5),
                Arguments.of(2, 5, 2),
                Arguments.of(5, 2, 2)
        );
    }

    @Test
    @DisplayName("Três valores iguais a zero")
    void shouldRejectTriangleWithAllZeroValues() {
        assertEquals(TriangleType.INVALID, classifier.classify(0, 0, 0));
    }
}
