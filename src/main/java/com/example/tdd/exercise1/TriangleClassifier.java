package com.example.tdd.exercise1;

public class TriangleClassifier {

    public TriangleType classify(int sideA, int sideB, int sideC) {
        if (!areValidSides(sideA, sideB, sideC)) {
            return TriangleType.INVALID;
        }

        if (!formsTriangle(sideA, sideB, sideC)) {
            return TriangleType.INVALID;
        }

        if (sideA == sideB && sideB == sideC) {
            return TriangleType.EQUILATERAL;
        }

        if (sideA == sideB || sideA == sideC || sideB == sideC) {
            return TriangleType.ISOSCELES;
        }

        return TriangleType.SCALENE;
    }

    private boolean areValidSides(int sideA, int sideB, int sideC) {
        return sideA > 0 && sideB > 0 && sideC > 0;
    }

    private boolean formsTriangle(int sideA, int sideB, int sideC) {
        return sideA + sideB > sideC
                && sideA + sideC > sideB
                && sideB + sideC > sideA;
    }
}
