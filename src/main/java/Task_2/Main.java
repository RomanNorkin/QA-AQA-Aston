package Task_2;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        phonebook phonebook = new phonebook();

        phonebook.add("Сидоров", "7(606)137-35-49");
        phonebook.add("Казюлькин", "7(749)468-89-02");
        phonebook.add("Марченков", "7(111)900-21-68");
        phonebook.add("Иванов", "7(614)223-51-32");
        phonebook.add("Владимирович", "7(474)228-56-67");
        phonebook.add("Иванов", "7(079)206-35-07");
        phonebook.add("Иванов", "7(447)874-20-27");
        phonebook.add("Казюлькин", "7(735)628-32-14");
        phonebook.add("Владимирович", "7(841)360-37-51");
        phonebook.add("Владимирович", "7(725)843-15-46");
        phonebook.add("Владимирович", "7(659)231-18-64");
        phonebook.add("Марченков", "7(945)017-27-06");

        System.out.println("\nПоиск номеров телефона по фамилиям:");

        String[] findNumber = {"Иванов", "Сидоров", "Казюлькин", "Марченков", "Владимирович"};

        for (String lastName : findNumber) {
            List<String> phones = phonebook.get(lastName);

            System.out.println("\nНайденные номера на фамилию " + lastName);
            for (int i = 0; i < phones.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + phones.get(i));
            }
        }

    }
}

