public class Lesson_7_Methods {

    public static long factorial(double n) {
        if (n < 0) {
            throw new IllegalArgumentException("Для отрицательных чисел нельзя вычислить факториал");
        } else if (n == 0) {
            System.out.println("Факториал числа " + n + " равен: 1");
        }
        long result = 1;

        for (int i = 1; i <= n; i++) {

            result *= i;
        }
        return result;
    }


    public double areaCalculator(double side1, double side2, double side3) {

        if (!((side1 + side2 > side3) && (side1 + side3 > side2) && (side2 + side3 > side1) &&
                (side1 > 0) && (side2 > 0) && (side3 > 0))) {
            throw new IllegalArgumentException("Треугольника с такими сторонами не существует!");
        } else {
            double p = (side1 + side2 + side3) / 2;
            return Math.sqrt(p * (p - side1) * (p - side2) * (p - side3));
        }
    }

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Делить на 0 нельзя");
        }
        return a / b;
    }

    public String compare(int a, int b) {
        if (a > b) {
            return a + " > " + b;
        } else if (a < b) {
            return a + " < " + b;
        } else {
            return a + " == " + b;
        }
    }

}
