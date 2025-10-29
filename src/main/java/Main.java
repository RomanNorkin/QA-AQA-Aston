import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 1.\n");
        Methods.printThreeWords();
        System.out.println("\nЗадание 2.\n");
        Methods.checkSumSign(5,6);
        System.out.println("\nЗадание 3.\n");
        Methods.printColor(150);
        System.out.println("\nЗадание 4.\n");
        Methods.compareNumbers(43,-112);
        System.out.println("\nЗадание 5.\n");
        Methods.check(11, 10);
        System.out.println("\nЗадание 6.\n");
        Methods.checkNumber(10);
        System.out.println("\nЗадание 7.\n");
        System.out.println(Methods.checkNumber2(45));
        System.out.println("\nЗадание 8.\n");
        Methods.task8(15, "JAVA");
        System.out.println("\nЗадание 9.\n");
        System.out.println(Methods.yearCheck(400));
        System.out.println("\nЗадание 10.\n");
        Methods.invert();
        System.out.println("\nЗадание 11.\n");
        Methods.fillArrey();
        System.out.println("\nЗадание 12.\n");
        Methods.task12();
        System.out.println("\nЗадание 13.\n");
        Methods.task13(10, 5);
        System.out.println("\nЗадание 14.\n");
        System.out.println(Arrays.toString(Methods.task14(10, 3)));
    }
}
