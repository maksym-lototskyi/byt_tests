package calculator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTests {
    private final Calculator calculator = new Calculator();

    @Test
    public void testThatAddOperationReturnsCorrectResult(){
        assertEquals(9, calculator.calculate(4, 5, "+"));
    }

    @Test
    public void testThatSubtractOperationReturnsCorrectResult(){
        assertEquals(2, calculator.calculate(5, 3, "-"));
    }

    @Test
    public void testThatMultiplyOperationReturnsCorrectResult(){
        assertEquals(15, calculator.calculate(5, 3, "*"));
    }

    @Test
    public void testThatDivideOperationReturnsCorrectResult(){
        assertEquals(-(3.0/7.0), calculator.calculate(3, -7, "/"));
    }

    @Test
    public void testThatProvidingUnsupportedOperationThrowsException(){
        assertThrows(IllegalArgumentException.class, () -> {calculator.calculate(2, 3, "_");});
    }

    @Test
    public void testThatDivisionByZeroThrowsException(){
        assertThrows(ArithmeticException.class, () -> {calculator.calculate(2, 0, "/");});
    }

    @Test
    public void testThatAdditionThrowsExceptionIfDoubleOverflow(){
        assertThrows(ArithmeticException.class, () -> {calculator.calculate(Double.MAX_VALUE, Double.MAX_VALUE, "+");});
    }

    @Test
    public void testThatSubtractionThrowsExceptionIfDoubleOverflow(){
        assertThrows(ArithmeticException.class, () -> {calculator.calculate(-Double.MAX_VALUE, Double.MAX_VALUE, "-");});
    }

    @Test
    public void testThatMultiplicationThrowsExceptionIfDoubleOverflow(){
        assertThrows(ArithmeticException.class, () -> {calculator.calculate(Double.MAX_VALUE, 2, "*");});
    }

    @Test
    public void testThatDivideThrowsExceptionIfDoubleOverflow(){
        assertThrows(ArithmeticException.class, () -> {calculator.calculate(Double.MAX_VALUE, 0.5, "/");});
    }

}