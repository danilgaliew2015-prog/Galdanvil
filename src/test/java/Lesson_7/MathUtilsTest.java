package Lesson_7;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class MathUtilsTest {

    private MathUtils mathUtils;

    @BeforeMethod
    public void setUp() {
        mathUtils = new MathUtils();
    }

    @Test
    public void testFactorial() {
        assertEquals(mathUtils.factorial(5), 120);
        assertEquals(mathUtils.factorial(0), 1);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testFactorialNegative() {
        mathUtils.factorial(-1);
    }

    @Test
    public void testTriangleArea() {
        assertEquals(mathUtils.triangleArea(3, 4, 5), 6.0, 0.0001);
    }

    @Test
    public void testArithmetic() {
        assertEquals(mathUtils.add(2, 3), 5);
        assertEquals(mathUtils.subtract(5, 3), 2);
        assertEquals(mathUtils.multiply(2, 5), 10);
        assertEquals(mathUtils.divide(5, 2), 2.5);
    }

    @Test(expectedExceptions = ArithmeticException.class)
    public void testDivideByZero() {
        mathUtils.divide(5, 0);
    }

    @Test
    public void testComparison() {
        assertTrue(mathUtils.isGreater(5, 3));
        assertFalse(mathUtils.isGreater(3, 5));
    }
}