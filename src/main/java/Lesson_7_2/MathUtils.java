package Lesson_7_2;

public class MathUtils {

    // 1. Факториал
    public int factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("Число не может быть отрицательным");
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // 2. Площадь треугольника
    public double triangleArea(double a, double b, double c) {
        double p = (a + b + c) / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    // 3. Арифметические действия
    public int add(int a, int b) { return a + b; }
    public int subtract(int a, int b) { return a - b; }
    public int multiply(int a, int b) { return a * b; }
    public double divide(int a, int b) {
        if (b == 0) throw new ArithmeticException("Деление на ноль!");
        return (double) a / b;
    }

    // 4. Сравнение двух чисел
    public boolean isGreater(int a, int b) {
        return a > b;
    }
}