package Task_1;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        Set<Student> students = new HashSet<>();

        students.add(new Student("Иван Петров", "TO", 1,
                Arrays.asList(4, 5, 3, 4, 5)));
        students.add(new Student("Мария Сидорова", "ЭCC", 1,
                Arrays.asList(2, 3, 2, 3, 2)));
        students.add(new Student("Алексей Козлов", "TO", 2,
                Arrays.asList(5, 5, 5, 4, 5)));
        students.add(new Student("Елена Новикова", "TO", 2,
                Arrays.asList(3, 3, 2, 3, 3)));
        students.add(new Student("Дмитрий Волков", "ДО", 3,
                Arrays.asList(4, 4, 4, 4, 4)));
        students.add(new Student("Сергей Бочков", "ЭCC", 1,
                Arrays.asList(4, 5, 4, 2, 3)));
        students.add(new Student("Анастасия Кругова", "TO", 3,
                Arrays.asList(3, 3, 3, 3, 3)));
        students.add(new Student("Андрей Колесник", "ЭCC", 2,
                Arrays.asList(2, 2, 2, 3, 2)));
        students.add(new Student("Владислав Серов", "ДО", 2,
                Arrays.asList(4, 3, 5, 5, 3)));
        students.add(new Student("София Светлакова", "ДО", 1,
                Arrays.asList(4, 5, 4, 5, 5)));
        students.add(new Student("Катерина Блинова", "ЭCC", 1,
                Arrays.asList(3, 5, 5, 4, 4)));
        students.add(new Student("Роман Царев", "TO", 3,
                Arrays.asList(5, 5, 5, 5, 5)));

        System.out.println("Список студентов. Распределение по курсам:\n");
        Student.printStudents(students, 1);
        Student.printStudents(students, 2);
        Student.printStudents(students, 3);
        Student.printStudents(students, 4);

        System.out.println("\nОтчисляем студентов средний балл которых <3.\nОставшиеся студенты:\n");

        Student.removeFailedStudents(students);
        for (Student student : students) {
            System.out.println(student);
        }

        System.out.println("\nПереводим студентов у которых средний балл >3 на следующий курс:\n");
        Student.promoteStudents(students);
        for (Student student : students) {
            System.out.println(student);
        }

        System.out.println("\nОбновлённые списки студентов:");
        Student.printStudents(students, 1);
        Student.printStudents(students, 2);
        Student.printStudents(students, 3);
        Student.printStudents(students, 4);
    }
}
