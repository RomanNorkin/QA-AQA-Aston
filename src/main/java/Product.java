/* Создать класс "Товар" с полями:
 * название, дата производства, производитель, страна происхождения, цена, состояние бронирования покупателем.
 * Конструктор класса должен заполнять эти поля при создании объекта.
 * Внутри класса «Товар» написать метод, который выводит информацию об объекте в консоль.
 */

public class Product {

    private String name;
    private String date;
    private String manufacturer;
    private String country;
    private int price;
    private boolean reservationStatus;

    public Product(String name, String date, String manufacturer, String country, int price, boolean reservationStatus) {

        this.name = name;
        this.date = date;
        this.manufacturer = manufacturer;
        this.country = country;
        this.price = price;
        this.reservationStatus = reservationStatus;

    }

    @Override
    public String toString() {
        return ("Название: " + name + "\nДата выпуска: " + date + "\nПроизводитель: "
                + manufacturer + "\nСтрана производитель: " + country + "\nЦена: "
                + price + "₽" + "\nСтатус резервации: " + reservationStatus + "\n\n");
    }
}
