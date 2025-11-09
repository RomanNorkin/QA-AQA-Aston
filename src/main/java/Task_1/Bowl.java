package Task_1;

public class Bowl extends Cat {
    static int catFoodBowl=5;

    public Bowl(String name) {
        super(name);
    }

    public void addFood() {
        if (catFoodBowl <= food) {
            catFoodBowl += food;
            System.out.println("\nВ миске осталось мало корма! Наложим ещё "+food+" корма!\n");
        }
    }
}
