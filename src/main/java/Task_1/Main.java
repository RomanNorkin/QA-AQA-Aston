package Task_1;

public class Main {
    public static void main(String[] args) {
        Cat cat1 = new Cat("Томас");
        Cat cat2 = new Cat("Мурзик");
        Cat cat3 = new Cat("Леопольд");
        Cat cat4 = new Cat("Масюня");
        Dog dog = new Dog("Мухтар");
        Dog dog1 = new Dog("Бобик");

        System.out.println("Во дворе гуляют животные: " + (Cat.getCatCount() + Dog.getDogCount()) + "\nКотиков: "
                + Cat.getCatCount() + "\nСобак: " + Dog.getDogCount());

        System.out.println("\nЖивотные бегают:\n");

        cat1.distance(123);
        cat2.distance(532);
        cat3.distance(12);
        cat4.distance(76);
        dog.distance(1000);
        dog1.distance(140);

        System.out.println("\n\nЖивотные плавают в бассейне:\n");

        cat1.swim(435);
        cat2.swim(3);
        cat3.swim(51);
        cat4.swim(532);
        dog.swim(1000);
        dog1.swim(7);

        System.out.println("\n\nКотики проголодались и пошли кушать:\n");
        Bowl bowl = new Bowl("Миска");
        Cat[] cats = {
                new Cat("Томас"),
                new Cat("Мурзик"),
                new Cat("Леопольд"),
                new Cat("Масюня")
        };
        for (Cat cat : cats) {
            cat.feed();
            System.out.println("В миске осталось "+ Bowl.catFoodBowl+" корма\n");
            bowl.addFood();
        }
    }
}
