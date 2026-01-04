package calc;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {

    @Test
    void sum() {
        assertEquals(10, Calculator.sum(5, 5).intValue());
        assertEquals(-15, Calculator.sum(-5, -10).intValue());
        assertEquals(0, Calculator.sum(0, 0).intValue());
    }

    @Test
    void sumNegative() {
        assertThrows(ArithmeticException.class, () -> Calculator.sum(1, 2147483647));
    }

    @Test
    void sub() {
        assertEquals(0, Calculator.sub(5, 5).intValue());
        assertEquals(-5, Calculator.sub(5, 10).intValue());
    }

    @Test
    void mul() {
        assertEquals(25, Calculator.mul(5, 5).intValue());
        assertEquals(0, Calculator.mul(0, 0).intValue());
        assertEquals(-50, Calculator.mul(-5, 10).intValue());
    }

    @Test
    void divPositive() {
        assertEquals(1, Calculator.div(5, 5).doubleValue(), Double.compare(1, 0.9999999999999999));
        assertEquals(-1, Calculator.div(-5, 5).doubleValue());
        assertEquals(2.5, Calculator.div(10, 4).doubleValue());
    }

    @Test
    void divNegative() {
        assertThrows(ArithmeticException.class, () -> Calculator.div(5, 0));
    }

    @Test
    void factorial1() {
        assertEquals(120, Calculator.factorial1(5).intValue());
        assertEquals(1, Calculator.factorial1(0).intValue());
        assertEquals(1, Calculator.factorial1(1).intValue());
        assertEquals(6, Calculator.factorial1(3).intValue());
//        assertEquals(51090942171709440000, Calculator.factorial1(21)); // not sure how to test that
    }

    @Test
    void factorial2() {
        assertEquals(120, Calculator.factorial2(5));
        assertEquals(1, Calculator.factorial2(0));
        assertEquals(1, Calculator.factorial2(1));
        assertEquals(6, Calculator.factorial2(3));
    }
}