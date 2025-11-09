package Task_1;

public class Cat extends Animal {
    boolean saturation;
    private static int catCount = 0;
    int food = 10;

    public Cat(String name) {
        super(name);
        this.name = name;
        saturation = false;
        catCount++;
    }

    public static int getCatCount() {
        return catCount;
    }

    public void distance(int dist) {
        if (dist <= 200) {
            System.out.println(name + " пробежал " + dist + " метров ");
        } else {
            System.out.println(name + " не может пробежать более 200 метров");
        }
    }

    public void swim(int sdist) {
        System.out.println("Коты не умеют плавать(ложь)");
    }

    public void feed() {

        if (food > Bowl.catFoodBowl) {
            System.out.println("Слишком мало корма в миске! " + name + " её не трогает.\nСытость = "+ saturation);

        } else {
            saturation = true;
            Bowl.catFoodBowl -= food;
            System.out.println(name + " сытый\nСытость = "+saturation);
        }
;
    }

}
