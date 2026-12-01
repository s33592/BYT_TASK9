package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Your tests for the Calculator class.
 * <p>
 * Write at least one test for every rule in the specification (the JavaDoc in Calculator.java).
 * Above every test, write a short comment explaining WHY you test this case.
 */
class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    /*
     * Testing if the add function works correctly
     * for positive numbers. Checking 3 things:
     * - Result is always positive
     * - Operation is associative
     * - Result is always correct independent of the input numbers
     */
    @ParameterizedTest
    @CsvSource({
          "2.0, 3.0, 5.0",
          "3.0, 2.0, 5.0",
          "2.5, 3.5, 6.0",
          "3.5, 2.5, 6.0",
          "0.1, 0.2, 0.3",
          "0.2, 0.1, 0.3",
          "0.0001, 0.0002, 0.0003",
          "0.0002, 0.0001, 0.0003"
    })
    void addWithTwoPositiveNumbers(double x, double y, double expected) {

        assertEquals(expected, calculator.add(x, y), DELTA);
    }

    /*
     * Testing if the add function works correctly
     * for negative numbers. Checking 3 things:
     * - Result is always negative
     * - Operation is associative
     * - Result is always correct independent of the input numbers
     */
    @ParameterizedTest
    @CsvSource({
        "-2.0, -3.0, -5.0",
        "-3.0, -2.0, -5.0",
        "-2.5, -3.5, -6.0",
        "-3.5, -2.5, -6.0",
        "-0.1, -0.2, -0.3",
        "-0.2, -0.1, -0.3",
        "-0.0001, -0.0002, -0.0003",
        "-0.0002, -0.0001, -0.0003"
    })
    void addWithTwoNegativeNumbers(double x, double y, double expected) {
        assertEquals(expected, calculator.add(x, y), DELTA);
    }

    /*
     * Testing if the add function works correctly
     * for numbers of opposite sign. Checking 3 things:
     * - Opposite sign numbers always give 0
     * - Swapping the input numbers gives the same result with different sign
     * - Result is always correct independent of the input numbers
     */
    @ParameterizedTest
    @CsvSource({
            "-2.0, 3.0, 1.0",
            "-2.0, 2.0, 0.0",
            "2.0, -3.0, -1.0",
            "3.0, -3.0, 0.0",
            "-2.1, 0.1, -2.0",
            "5.4, -0.4, 5.0",
            "0.1, -0.2, -0.1"
    })
    void addWithDifferentSignNumbers(double x,double y,double expected) {
        assertEquals(expected,calculator.add(x, y), DELTA);
    }

    /*
     * EDGE CASE: Addition with 0 always gives as a result the other input number
     */
    @ParameterizedTest
    @CsvSource({
            "1.0, 0.0, 1.0",
            "0.0, 2.0, 2.0",
            "2.5, 0.0, 2.5",
            "0.0, 5.65, 5.65",
            "0.3, 0.0, 0.3",
            "0.0, 0.3, 0.3",
            "-1.0, 0.0, -1.0",
            "0.0, -2.0, -2.0",
            "-2.5, 0.0, -2.5",
            "0.0, -7.89, -7.89",
            "-0.3, 0.0, -0.3",
            "0.0, -0.3, -0.3",
            "0.0, 0.0, 0.0"
    })
    void addWithZero(double x, double y, double expected) {
        assertEquals(expected, calculator.add(x, y), DELTA);
    }

    /*
     * Testing if the subtract function works correctly
     * for positive numbers. Checking 3 things:
     * - Same input numbers always give 0
     * - Swapping the inputs gives the same number with different sign
     * - Result is always correct independent of the input numbers
     */
    @ParameterizedTest
    @CsvSource({
            "5.0, 5.0, 0.0",
            "3.14, 3.14, 0.0",
            "3.0, 2.0, 1.0",
            "2.0, 3.0, -1.0",
            "2.5, 3.5, -1.0",
            "3.5, 2.5,  1.0",
            "0.5, 0.2, 0.3",
            "0.2, 0.5, -0.3",
            "0.0002, 0.0001, 0.0001",
            "0.0001, 0.0002, -0.0001"
    })
    void subtractWithTwoPositiveNumbers(double x, double y, double expected) {
        assertEquals(expected, calculator.subtract(x, y), DELTA);
    }

    /*
     * Testing if the subtract function works correctly
     * for negative numbers. Checking 3 things:
     * - Same numbers always give 0
     * - Swapping the input numbers gives the same result with different sign
     * - Result is always correct independent of the input numbers
     */
    @ParameterizedTest
    @CsvSource({
            "-5.0, -5.0, 0.0",
            "-3.14, -3.14, 0.0",
            "-3.0, -2.0, -1.0",
            "-2.0, -3.0, 1.0",
            "-2.5, -3.5, 1.0",
            "-3.5, -2.5, -1.0",
            "-0.5, -0.2, -0.3",
            "-0.2, -0.5, 0.3",
            "-0.0002, -0.0001, -0.0001",
            "-0.0001, -0.0002, 0.0001"
    })
    void subtractWithTwoNegativeNumbers(double x, double y, double expected) {
        assertEquals(expected, calculator.subtract(x, y), DELTA);
    }

    /*
     * Testing if the subtract function works correctly
     * for numbers of opposite sign. Checking 3 things:
     * - Same numbers always give 0
     * - Swapping the input numbers gives the same result with different sign
     * - Result is always correct independent of the input numbers
     */
    @ParameterizedTest
    @CsvSource({
            "-2.0, 3.0, -5.0",
            "3.0, -2.0, 5.0",
            "-1.14, 2, -3.14",
            "2, -1.14, 3.14",
            "-2.1, 2.1, -4.2",
            "5.4, -0.6, 6.0",
            "0.1, -0.2, 0.3"
    })
    void subtractWithDifferentSignNumbers(double x, double y, double expected) {
        assertEquals(expected, calculator.subtract(x, y), DELTA);
    }

    /*
     * EDGE CASE: Subtraction with 0 doesn't change the numbers
     * magnitude only sign depending on its position:
     * - Number is the same if 0 is the subtrahend
     * - Number changes sign if 0 is the minuend
     */
    @ParameterizedTest
    @CsvSource({
            "1.0, 0.0, 1.0",
            "0.0, 2.0, -2.0",
            "2.5, 0.0, 2.5",
            "0.0, 5.65, -5.65",
            "0.3, 0.0, 0.3",
            "0.0, 0.3, -0.3",
            "-1.0, 0.0, -1.0",
            "0.0, -2.0, 2.0",
            "-2.5, 0.0, -2.5",
            "0.0, -7.89, 7.89",
            "-0.3, 0.0, -0.3",
            "0.0, -0.3, 0.3",
            "0.0, 0.0, 0.0"
    })
    void subtractWithZero(double x, double y, double expected) {
        assertEquals(expected, calculator.subtract(x, y), DELTA);
    }

    /*
     * Testing if the multiply function works correctly for
     * positive numbers. Checking 3 things:
     * - Result is positive
     * - Operation is associative
     * - Result is always correct independent of the input numbers
     */
    @ParameterizedTest
    @CsvSource({
            "1.0, 1.0, 1.0",
            "1.0, 34.0, 34.0",
            "67.0, 1.0, 67.0",
            "1.0, 6.53, 6.53",
            "3.14, 1.0, 3.14",
            "1.0, 2.71, 2.71",
            "2.0, 3.0, 6.0",
            "3.0, 2.0, 6.0",
            "2.5, 3.5, 8.75",
            "3.5, 2.5, 8.75",
            "0.1, 0.3, 0.03",
            "0.3, 0.1, 0.03",
    })
    void multiplyWithTwoPositiveNumbers(double x, double y, double expected) {
        assertEquals(expected, calculator.multiply(x, y), DELTA);
    }

    /*
     * Testing if the multiply function works correctly for
     * negative numbers. Checking 3 things:
     * - Result is positive
     * - Operation is associative
     * - Result is always correct independent of the input numbers
     */
    @ParameterizedTest
    @CsvSource({
            "-1.0, -1.0, 1.0",
            "-1.0, -34.0, 34.0",
            "-67.0, -1.0, 67.0",
            "-1.0, -6.53, 6.53",
            "-3.14, -1.0, 3.14",
            "-1.0, -2.71, 2.71",
            "-2.0, -3.0, 6.0",
            "-3.0, -2.0, 6.0",
            "-2.5, -3.5, 8.75",
            "-3.5, -2.5, 8.75",
            "-0.1, -0.3, 0.03",
            "-0.3, -0.1, 0.03",
    })
    void multiplyWithTwoNegativeNumbers(double x, double y, double expected) {
        assertEquals(expected, calculator.multiply(x, y), DELTA);
    }

    /*
     * Testing if the multiply function works correctly for
     * numbers of different sign. Checking 3 things:
     * - Result is negative
     * - Operation is associative
     * - Result is always correct independent of the input numbers
     */
    @ParameterizedTest
    @CsvSource({
            "-1.0, 1.0, -1.0",
            "1.0, -1.0, -1.0",
            "1.0, -34.0, -34.0",
            "67.0, -1.0, -67.0",
            "1.0, -6.53, -6.53",
            "3.14, -1.0, -3.14",
            "1.0, -2.71, -2.71",
            "-2.0, 3.0, -6.0",
            "-3.0, 2.0, -6.0",
            "-2.5, 3.5, -8.75",
            "-3.5, 2.5, -8.75",
            "-0.1, 0.3, -0.03",
            "-0.3, 0.1, -0.03",
    })
    void multiplyWithTwoDifferentSignNumbers(double x, double y, double expected) {
        assertEquals(expected, calculator.multiply(x, y), DELTA);
    }

    /*
     * EDGE CASE: multiplication with 0 is always equal to 0
     */
    @ParameterizedTest
    @CsvSource({
            "1.0, 0.0",
            "0.0, 2.0",
            "2.5, 0.0",
            "0.0, 5.65",
            "0.3, 0.0",
            "0.0, 0.3",
            "-1.0, 0.0",
            "0.0, -2.0",
            "-2.5, 0.0",
            "0.0, -7.89",
            "-0.3, 0.0",
            "0.0, -0.3",
            "0.0, 0.0"
    })
    void multiplyWithZero(double x, double y) {
        assertEquals(0.0, calculator.multiply(x, y), DELTA);
    }

    /*
     * Testing if the divide function works correctly for
     * positive numbers. Checking 3 things:
     * - Result is positive
     * - Operation is not associative
     * - Result is always correct independent of the input numbers
     */
    @ParameterizedTest
    @CsvSource({
            "54.0,54.0, 1.0",
            "1.0, 1.0, 1.0",
            "2.0, 1.0, 2.0",
            "1.0, 2.0, 0.5",
            "5.0, 2.0, 2.5",
            "2.0, 5.0, 0.4",
            "0.6, 0.3, 2.0",
            "0.3, 0.6, 0.5",
            "0.6, 2.0, 0.3",
            "0.1, 0.3, 0.3333333333333333"
    })
    void divideWithTwoPositiveNumbers(double x, double y, double expected) {
        assertEquals(expected, calculator.divide(x, y), DELTA);
    }

    /*
     * Testing if the divide function works correctly for
     * negative numbers. Checking 3 things:
     * - Result is positive
     * - Operation is not associative
     * - Result is always correct independent of the input numbers
     */
    @ParameterizedTest
    @CsvSource({
            "-54.0,-54.0, 1.0",
            "-1.0, -1.0, 1.0",
            "-2.0, -1.0, 2.0",
            "-1.0, -2.0, 0.5",
            "-5.0, -2.0, 2.5",
            "-2.0, -5.0, 0.4",
            "-0.6, -0.3, 2.0",
            "-0.3, -0.6, 0.5",
            "-0.6, -2.0, 0.3",
            "-0.1, -0.3, 0.3333333333333333"
    })
    void divideWithTwoNegativeNumbers(double x, double y, double expected) {
        assertEquals(expected, calculator.divide(x, y), DELTA);
    }

    /*
     * Testing if the divide function works correctly for
     * numbers of different sign. Checking 3 things:
     * - Result is negative
     * - Operation is not associative
     * - Result is always correct independent of the input numbers
     */
    @ParameterizedTest
    @CsvSource({
            "54.0, -54.0, -1.0",
            "-54.0, 54.0, -1.0",
            "-1.0, 1.0, -1.0",
            "1.0, -1.0, -1.0",
            "-2.0, 1.0, -2.0",
            "1.0, -2.0, -0.5",
            "-5.0, 2.0, -2.5",
            "-2.0, 5.0, -0.4",
            "-0.6, 0.3, -2.0",
            "-0.3, 0.6, -0.5",
            "-0.6, 2.0, -0.3",
            "0.1, -0.3, -0.3333333333333333"
    })
    void divideWithDifferentSignNumbers(double x, double y, double expected) {
        assertEquals(expected, calculator.divide(x, y), DELTA);
    }

    /*
     * EDGE CASE:  0 divided by any number is equal to 0
     */
    @ParameterizedTest
    @CsvSource({
            "1.0",
            "0.3",
            "2.71",
            "5.55",
            "-4.0",
            "-3.14",
            "-87.9",
            "-0.3333"
    })
    void divideWithZero(double y) {
        assertEquals(0.0, calculator.divide(0.0, y), DELTA);
    }

    /*
     * EDGE CASE: division by 0 is not a defined operation
     */
    @ParameterizedTest
    @CsvSource({
            "1.0",
            "0.3",
            "0.0",
            "2.71",
            "-4.0",
            "-3.14",
            "-0.3333"
    })
    void divideByZero(double x) {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(x, 0.0));
    }

    /*
     * Testing if the power function works correctly for
     * positive base and exponents. Checking if number type
     * doesn't affect the final result
     */
    @ParameterizedTest
    @CsvSource({
            "1.0, 1, 1.0",
            "1.0, 2, 1.0",
            "1.0, 10, 1.0",
            "2.0, 1, 2.0",
            "0.3, 1, 0.3",
            "2.0, 2, 4.0",
            "2.0, 3, 8.0",
            "2.0, 10, 1024.0",
            "3.0, 3, 27.0",
            "3.0, 4, 81.0",
            "5.0, 3, 125.0",
            "10.0, 2, 100.0",
            "2.5, 2, 6.25",
            "0.5, 2, 0.25",
            "0.5, 3, 0.125",
            "0.1, 2, 0.01",
            "1.5, 3, 3.375"
    })
    void powerWithPositiveBaseAndExponent(double x, int y, double expected) {
        assertEquals(expected, calculator.power(x, y), DELTA);
    }

    /*
     * Testing if the power function works correctly for
     * negative base and exponents
     */
    @ParameterizedTest
    @CsvSource({
            "-1.0, -1, -1.0",
            "-1.0, -2, 1.0",
            "-1.0, -3, -1.0",
            "-2.0, -1, -0.5",
            "-2.0, -2, 0.25",
            "-2.0, -3, -0.125",
            "-2.0, -4, 0.0625",
            "-3.0, -1, -0.3333333333333333",
            "-4.0, -2, 0.0625",
            "-5.0, -1, -0.2",
            "-0.5, -1, -2.0",
            "-0.5, -2, 4.0",
            "-0.5, -3, -8.0",
            "-2.5, -2, 0.16"
    })
    void powerWithNegativeBaseAndExponent(double x, int y, double expected) {
        assertEquals(expected,calculator.power(x,y),DELTA);
    }
    /*
     * Testing if the power function works correctly for
     * base and exponents of different sign.
     */
    @ParameterizedTest
    @CsvSource({
            "2.0, -1, 0.5",
            "2.0, -2, 0.25",
            "2.0, -3, 0.125",
            "3.0, -1, 0.3333333333333333",
            "3.0, -2, 0.1111111111111111",
            "4.0, -2, 0.0625",
            "5.0, -1, 0.2",
            "10.0, -1, 0.1",
            "0.5, -1, 2.0",
            "0.5, -2, 4.0",
            "2.5, -1, 0.4",
            "2.5, -2, 0.16"
    })
    void powerWithDifferentSignBaseAndExponent(double x, int y, double expected) {
        assertEquals(expected, calculator.power(x, y), DELTA);
    }

    /*
     * EDGE CASE: 0 raised to any positive exponent is 0
     */
    @ParameterizedTest
    @CsvSource({
            "1",
            "2",
            "3",
            "4",
            "10",
            "100"
    })
    void powerWithZeroBasePositiveExponent(int y){
        assertEquals(0.0, calculator.power(0.0, y), DELTA);
    }

    /*
     * EDGE CASE: 0 to the power of a negative number is not a defined operation
     */
    @ParameterizedTest
    @CsvSource({
            "-1",
            "-2",
            "-3",
            "-4",
            "-10",
            "-100"
    })
    void powerWithZeroBaseNegativeExponent(int y){
        assertThrows(IllegalArgumentException.class, ()-> calculator.power(0.0,y));
    }

    /*
     * EDGE CASE: A non-zero number raised to the power of 0 always equals 1
     */
    @ParameterizedTest
    @CsvSource({
            "1.0",
            "2.0",
            "3.14",
            "10.0",
            "-1.0",
            "-2.0",
            "-3.14",
            "-10.0"
    })
    void powerWithZeroExponent(double x){
        assertEquals(1.0, calculator.power(x, 0), DELTA);
    }

    /*
     * EDGE CASE: 0 to the power of 0 is not a defined operation
     */
    @Test
    void powerWithZeroBaseAndZeroExponent() {
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0.0, 0));
    }

    /*
     *  Testing if the sqrt function works for its expected inputs:
     *  positive integers , positive doubles and 0
     */
    @ParameterizedTest
    @CsvSource({
            "0.0, 0.0",
            "1.0, 1.0",
            "4.0, 2.0",
            "9.0, 3.0",
            "16.0, 4.0",
            "25.0, 5.0",
            "0.1111111111111111, 0.3333333333333333",
            "0.25, 0.5",
            "0.09, 0.3",
            "100.0, 10.0",
            "625.0, 25.0"
    })
    void sqrtWithNonNegativeNumbers(double x, double expected) {
        assertEquals(expected, calculator.sqrt(x), DELTA);
    }

    /*
     * EDGE CASE: The square root of a negative number is not a defined operation
     */
    @ParameterizedTest
    @CsvSource({
            "-1.0",
            "-4.0",
            "-9.0",
            "-3.1415",
            "-2.71",
            "-0.25",
            "-100.0",
            "-0.0001"
    })
    void sqrtWithNegativeNumbers(double x) {
        assertThrows(IllegalArgumentException.class,() -> calculator.sqrt(x));
    }

    /*
     * EDGE CASE: The factorial of a negative number is not a defined operation
     */
    @ParameterizedTest
    @CsvSource({
            "-1",
            "-2",
            "-3",
            "-5",
            "-10",
            "-100",
            "-100000000"
    })
    void factorialWithNegativeNumbers(int x){
        assertThrows(IllegalArgumentException.class,() -> calculator.factorial(x));
    }

    /*
     * Testing if the factorial function works for all values <= 20
     * as their result is representable within a long
     */
    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "1, 1",
            "2, 2",
            "3, 6",
            "4, 24",
            "5, 120",
            "6, 720",
            "7, 5040",
            "8, 40320",
            "10, 3628800",
            "12, 479001600",
            "15, 1307674368000",
            "20, 2432902008176640000"
    })
    void factorialWithPositiveNumbers(int n, long expected) {
        assertEquals(expected, calculator.factorial(n));
    }

    /*
     * EDGE CASE: For values > 20 the result of
     * a factorial can't be represented in a long
     */
    @ParameterizedTest
    @CsvSource({
            "21",
            "22",
            "23",
            "25",
            "30",
            "100",
            "1000000"
    })
    void factorialWithPositiveNumbersThatOverflow(int n) {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(n));
    }
}
