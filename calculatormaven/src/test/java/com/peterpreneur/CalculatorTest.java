package com.peterpreneur;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

    @BeforeAll
    static void setup() {
        Calculator calculator = new Calculator();
        System.out.println("Executing @BeforeAll method");
    }

    @AfterAll
    static void cleanup() {
        System.out.println("Executing @Afterall method");
    }

    @BeforeEach
    void beforeEachTestMethod() {
        System.out.println("BeforeEach");
    }

    @DisplayName("Test 1")
    @Test
    void testIntegerDivision() {
        // Arrange
        int dividend = 4;
        int divisor = 2;
        int expectedResult = 2;

        // Act
        int result = calculator.integerDivision(dividend, divisor);

        // Assert
        assertEquals(expectedResult, result, "Salah disini");

    }

    @DisplayName("Test1")
    @Test
    void integerSubstraction() {
        int minuend = 4;
        int subtrahend = 2;
        int expectedResult = 2;
        int actualResult = calculator.integerDivision(minuend, subtrahend);

        assertEquals(expectedResult, actualResult,
                () -> minuend + "=" + subtrahend + "did not produce " + expectedResult);
    }

    @DisplayName("Divide by Two")
    @Test
    void testIntegerDivision_WhenFourIsDividedByTwo() {
        ArithmeticException actualExpression = assertThrows(ArithmeticException.class,
                () -> {
                    calculator.integerDivision(2, 4);
                },
                "test");
        assertEquals("test", actualExpression);

    }

    @DisplayName("Here")
    @Test
    void testIntegerDivision_WhenDividenIsDividedByTwo_ShouldReturnTwo() {

    }

}
