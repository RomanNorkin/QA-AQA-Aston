
public class Main {
    public static void main(String[] args) {

        Product[] productsArray = new Product[5];

        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Южная Корея", 96848, true);

        productsArray[1] = new Product("HUAWEI nova 14 Pro", "19.05.2025",
                "Huawei Corp.", "Китай", 46999, false);

        productsArray[2] = new Product("LG UltraGear OLED GX9 5K2K Dual-Mode 45", "06.08.2024",
                "LG Electronics", "Южная Корея", 180000, false);

        productsArray[3] = new Product("DEXP WF-7B1G", "15.03.2022",
                "DNS", "Китай, Россия", 25000, true);

        productsArray[4] = new Product("RC-18IRTRU(S)", "15.02.2021",
                "Toshiba Corp.", "Япония", 5000, true);

        System.out.println("Задания 1,2.\nОписания товаров:\n\n");
        for (Product i : productsArray)
            System.out.println(i);

        Park.Attractions attraction1 = new Park.Attractions("Детский поезд", "10:00 - 18:00", 90);
        Park.Attractions attraction2 = new Park.Attractions("Колесо обозрения", "09:00 - 22:00", 150);
        Park.Attractions attraction3 = new Park.Attractions("Комната смеха", "10:00 - 18:00", 150);

        System.out.println("Задание 3.\n\nНазвание первого атракциона: " + attraction1.getName() +
                "\nВремя работы второго атракциона: " + attraction2.getTime() +
                "\nЦена третьего атракциона: " + attraction3.getCost() + "₽");
    }

}
