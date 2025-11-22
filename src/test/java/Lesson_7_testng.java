import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;


public class Lesson_7_testng {

    public static class Factorial {
        int n = 3;

        @Test
        public void factorialNegativeNum() {

            assertTrue(n < 0);
            throw new IllegalArgumentException("Для отрицательных чисел нельзя вычислить факториал");

        }

        @Test
        public void factorialEqualZero() {
            assertEquals(0, n);
            System.out.println("Факториал числа " + n + " равен: 1");
        }

        @Test
        public void factorial() {

            assertTrue(n > 0);

            int result = 1;

            for (int i = 1; i <= n; i++) {

                result *= i;

            }

            System.out.println("Факториал числа " + n + " равен: " + result);

        }


    }

    public static class triangleArea {
        double side1 = 3, side2 = 4, side3 = 3;

        @Test
        void triangleCheck() {
            if (!((side1 + side2 > side3) && (side1 + side3 > side2) && (side2 + side3 > side1) &&
                    (side1 > 0) && (side2 > 0) && (side3 > 0))) {
                throw new IllegalArgumentException("Треугольника с такими сторонами не существует!");
            } else {
                System.out.println("Треугольник существует!");
            }
        }

        @Test
        void areaCalculate() {
            double p = (side1 + side2 + side3) / 2;
            double area = Math.sqrt(p * (p - side1) * (p - side2) * (p - side3));

            System.out.println("Площадь треугольника: " + area);
        }
    }

    public static class Arithmetics {
        double integerA = 4, integerB = 5;

        @Test
        void plus() {
            System.out.println("Сложение:\n" + integerA + " + " + integerB + " = " + (integerA + integerB));
        }

        @Test
        void minus() {
            System.out.println("Вычитание:\n" + integerA + " - " + integerB + " = " + (integerA - integerB));
        }

        @Test
        void multiply() {
            System.out.println("Умножение:\n" + integerA + " * " + integerB + " = " + (integerA * integerB));
        }

        @Test
        void divide() {
            assertTrue(integerB > 0);
            System.out.println("Деление:\n" + integerA + " / " + integerB + " = " + (integerA / integerB));
        }

    }

    public static class Comparator {
        int integerA = 4, integerB = 8;

        @Test
        void moreThan() {
            assertTrue(integerA > integerB);
            System.out.println(integerA + " > " + integerB);
        }

        @Test
        void lessThan() {
            assertTrue(integerA < integerB);
            System.out.println(integerA + " < " + integerB);
        }

        @Test
        void equals() {
            assertTrue(integerA == integerB);
            System.out.println(integerA + " == " + integerB);
        }
    }
}




