import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

@TestClassOrder(ClassOrderer.OrderAnnotation.class)

public class Lesson_7_junit_5 {

    @Nested
    @Order(1)
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @DisplayName("Факториал числа")
    class factorialCalculator {
        int n = 1;

        @Test
        @Order(1)
        @DisplayName("Проверка, является ли число отрицательныи")
        void factorialNegativeNum() {
            assertTrue(n < 0);
            throw new IllegalArgumentException("Для отрицательных чисел нельзя вычислить факториал");
        }


        @Test
        @Order(2)
        @DisplayName("Проверка, ровняется ли число нулю.")
        void factorialEqualZero() {
            assertEquals(0, n);
            System.out.println("Факториал числа " + n + " равен: 1");
        }

        @Test
        @Order(3)
        @DisplayName("Вычисление факториала")
        void factorial() {

            assertTrue(n > 0);

            int result = 1;

            for (int i = 1; i <= n; i++) {

                result *= i;

            }

            System.out.println("Факториал числа " + n + " равен: " + result);

        }
    }

    @Nested
    @Order(2)
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @DisplayName("Площадь треугольника")
    class triangleArea {
        double side1 = 3, side2 = 4, side3 = 3;

        @Test
        @Order(1)
        @DisplayName("Проверка на существование треугольника")
        void triangleCheck() {
            if (!((side1 + side2 > side3) && (side1 + side3 > side2) && (side2 + side3 > side1) &&
                    (side1 > 0) && (side2 > 0) && (side3 > 0))) {
                throw new IllegalArgumentException("Треугольника с такими сторонами не существует!");
            }else {
                System.out.println("Треугольник существует!");
            }
        }

        @Test
        @Order(2)
        @DisplayName("Подсчёт площади треугольника")
        void areaCalculate() {
            double p = (side1 + side2 + side3) / 2;
            double area = Math.sqrt(p * (p - side1) * (p - side2) * (p - side3));

            System.out.println("Площадь треугольника: " + area);
        }
    }


    @Nested
    @Order(3)
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @DisplayName("Арифметические действия")
    class arithmetic {
        double integerA = 4, integerB = 5;

        @Test
        @Order(1)
        @DisplayName("Сложение")
        void plus() {
            System.out.println("Сложение:\n" + integerA + " + " + integerB + " = " + (integerA + integerB));
        }

        @Test
        @Order(2)
        @DisplayName("Вычитание")
        void minus() {
            System.out.println("Вычитание:\n" + integerA + " - " + integerB + " = " + (integerA - integerB));
        }

        @Test
        @Order(3)
        @DisplayName("Умножение")
        void multiply() {
            System.out.println("Умножение:\n" + integerA + " * " + integerB + " = " + (integerA * integerB));
        }

        @Test
        @Order(4)
        @DisplayName("Деление")
        void divide() {
            assertTrue(integerB > 0);
            System.out.println("Деление:\n" + integerA + " / " + integerB + " = " + (integerA / integerB));
        }

    }

    @Nested
    @Order(4)
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @DisplayName("Сравнение двух целых чисел")
    class compare {
        int integerA = 4, integerB = 8;

        @Test
        @Order(1)
        @DisplayName("Больше")
        void moreThan() {
            assumeTrue(integerA > integerB);
            System.out.println(integerA + " > " + integerB);
        }

        @Test
        @Order(2)
        @DisplayName("Меньше")
        void lessThan() {
            assumeTrue(integerA < integerB);
            System.out.println(integerA + " < " + integerB);
        }

        @Test
        @Order(3)
        @DisplayName("Равно")
        void equals() {
            assumeTrue(integerA == integerB);
            System.out.println(integerA + " == " + integerB);
        }
    }
}