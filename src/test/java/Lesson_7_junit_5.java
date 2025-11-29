import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)

public class Lesson_7_junit_5 {

    private Lesson_7_Methods dothing;

    @BeforeEach
    void setUp() {
        dothing = new Lesson_7_Methods();
    }

    @ParameterizedTest
    @CsvSource({"1,1", "6,3", "9,5","1,0","720,6"})
    @Order(1)
    @DisplayName("Факториал числа")
    void factorialCalculate(double expected, double answer) {
        assertEquals(expected, dothing.factorial(answer));
        System.out.println("Факториал числа " + answer + " = " + dothing.factorial(answer));
    }


    @ParameterizedTest
    @CsvSource({"5,5,3", "3,3,3", "99,3,3"})
    @Order(2)
    @DisplayName("Площадь треугольника")
    void triangleAreaCalculate(double side1, double side2, double side3) {
        System.out.println("Площадь треугольника = " + dothing.areaCalculator(side1, side2, side3));
    }


    @ParameterizedTest
    @CsvSource({"752, 325", "123, 4", "83, 0"})
    @Order(3)
    @DisplayName("Арифметические действия")
    void Math(double a, double b) {
        assumeTrue((a + b) == dothing.add(a, b));
        System.out.println(a + " + " + b + " = " + dothing.add(a, b));
        assumeTrue((a - b) == dothing.subtract(a, b));
        System.out.println(a + " - " + b + " = " + dothing.subtract(a, b));
        assumeTrue((a * b) == dothing.multiply(a, b));
        System.out.println(a + " * " + b + " = " + dothing.multiply(a, b));
        assumeTrue(dothing.divide(a, b) == (a / b));
        System.out.println(a + " / " + b + " = " + dothing.divide(a, b));

    }

    @ParameterizedTest
    @CsvSource({
            "10, 10, '10 > 5'",
            "3, 8, '3 < 8'",
            "99, 7, '7 == 7'",
            "-2, -5, '-2 > -5'",
            "0, 1, '0 == 0'"
    })
    @Order(4)
    @DisplayName("Сравнение двух целых чисел")
    void comparator(int a, int b, String thing) {
        assertEquals(thing, dothing.compare(a, b));
        System.out.println(dothing.compare(a, b));
    }

}

