package com.lcwd.test;

import com.lcwd.test.services.CalculatorService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {
    @Test
    void addShouldReturnSum(){
        CalculatorService calc=new CalculatorService();
        assertEquals(5, calc.addTwoNumbers(2, 3));
    }
    @Test
    void subtractShouldReturnDifference() {
        CalculatorService calc = new CalculatorService();
        assertEquals(6, calc.productTwoNumbers(3, 2));
    }

    @Test
    void divideByZeroShouldThrow() {
        CalculatorService calc = new CalculatorService();
        assertThrows(IllegalArgumentException.class, () -> calc.divideTwoNumbers(5, 0));
    }
}
