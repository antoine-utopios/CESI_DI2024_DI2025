package fr.gharrowbm.basics;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    void twoPlusTwoShouldEqualFour() {
        Calculator calculator = new Calculator();
        assertEquals(4, calculator.add(2, 2));
    }

    @Test
    void fourMinusTwoShouldEqualTwo() {
        Calculator calculator = new Calculator();
        assertEquals(2, calculator.subtract(4, 2));
    }
}