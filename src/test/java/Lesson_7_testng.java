import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;


public class Lesson_7_testng {

    private static Lesson_7_Methods dothing;

    @BeforeTest
    void setUp() {
        dothing = new Lesson_7_Methods();
    }

    @DataProvider(name = "factorialData")
    public Object[][] factorialData() {
        return new Object[][]{
                {1, 0},
                {1, 1},
                {2, 2},
                {6, 3},
                {24, 4},
                {120, 5},
                {720, 6}
        };
    }

    @DataProvider(name = "triangularData")
    public Object[][] triangularData() {
        return new Object[][]{
                {4, 5, 6},
                {6, 6, 6},
                {99, 3, 3}
        };
    }

    @DataProvider(name = "arithmeticsData")
    public Object[][] arithmeticsData() {
        return new Object[][]{
                {5, 4},
                {432, 643},
                {5, 43},
                {12, 0},
        };
    }

    @DataProvider(name = "comparatorData")
    public Object[][] comparatorData() {
        return new Object[][]{
                {10, 10, "10 > 5"},
                {3, 8, "3 < 8"},
                {99, 7, "7 == 7"},
                {-2, -5, "-2 > -5"},
                {0, 1, "0 == 0"}
        };
    }

        @Test(testName = "Вычисление факториала",
                dataProvider = "factorialData",
                groups = {"F"},
                priority = 1)
        void factorialCalculator(double expected, double answer) {
            assertEquals(expected, dothing.factorial(answer));
            System.out.println("Факториал числа " + answer + " = " + dothing.factorial(answer));
        }

        @Test(testName = "Вычисление площади треугольника",
                dataProvider = "triangularData",
                groups = {"T"},
                priority = 2)
        void triangleAreaCalculate(double side1, double side2, double side3) {
            System.out.println("Площадь треугольника = " + dothing.areaCalculator(side1, side2, side3));
        }


        @Test(testName = "Арифметические действия",
                dataProvider = "arithmeticsData",
                groups = {"A"},
                priority = 3)
        void Math(double a, double b) {
            assertTrue((a + b) == dothing.add(a, b));
            System.out.println(a + " + " + b + " = " + dothing.add(a, b));
            assertTrue((a - b) == dothing.subtract(a, b));
            System.out.println(a + " - " + b + " = " + dothing.subtract(a, b));
            assertTrue((a * b) == dothing.multiply(a, b));
            System.out.println(a + " * " + b + " = " + dothing.multiply(a, b));
            assertTrue(dothing.divide(a, b) == (a / b));
            System.out.println(a + " / " + b + " = " + dothing.divide(a, b));
        }

        @Test(testName = "Сравнение чисел",
                dataProvider = "comparatorData",
                groups = {"C"},
                priority = 4)
        void comparator(int a, int b, String thing) {
            assertEquals(thing, dothing.compare(a, b));
            System.out.println(dothing.compare(a, b));
        }
    }





