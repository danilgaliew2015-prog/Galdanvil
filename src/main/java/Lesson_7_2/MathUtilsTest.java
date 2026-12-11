package Lesson_7_2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MathUtilsTest {

    // Создаем объект один раз перед каждым тестом
    private MathUtils mathUtils;

    @BeforeEach
    public void setUp() {
        mathUtils = new MathUtils();
    }

    @Test
    public void testFactorial() {
        assertEquals(120, mathUtils.factorial(5));
        assertEquals(1, mathUtils.factorial(0));
        assertThrows(IllegalArgumentException.class, () -> mathUtils.factorial(-1));
    }

    @Test
    public void testTriangleArea() {
        assertEquals(6.0, mathUtils.triangleArea(3, 4, 5), 0.0001);
    }

    @Test
    public void testArithmetic() {
        assertEquals(5, mathUtils.add(2, 3));
        assertEquals(2, mathUtils.subtract(5, 3));
        assertEquals(10, mathUtils.multiply(2, 5));
        assertEquals(2.5, mathUtils.divide(5, 2));
        assertThrows(ArithmeticException.class, () -> mathUtils.divide(5, 0));
    }

    @Test
    public void testComparison() {
        assertTrue(mathUtils.isGreater(5, 3));
        assertFalse(mathUtils.isGreater(3, 5));
    }
}
