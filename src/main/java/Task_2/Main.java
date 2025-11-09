package Task_2;

public class Main {
    public static void main(String[] args) {
        ShapeandColours[] figures = {
                new Circle(5.0, "Красный", "Черный"),
                new Rectangle(4.0, 6.0, "Синий", "Белый"),
                new Triangular(3.0, 4.0, 5.0, "Зеленый", "Желтый"),

        };
        for (int i = 0; i < figures.length; i++) {
            System.out.println("\n\nФигура " + (i + 1) + ":");

            if (figures[i] instanceof Circle) {
                Circle circle = (Circle) figures[i];
                System.out.println("\nКруг - ○\nПериметр = " + circle.calculatePerimeter() + "\nПлощадь = "
                        + circle.calculateArea() + "\nЦвет обводки: " + circle.getBorderColor() + "\nЦвет заполнения: "
                        + circle.getInnerColor());
            } else if (figures[i] instanceof Rectangle) {
                Rectangle rectangle = (Rectangle) figures[i];
                System.out.println("\nПрямоугольник - □\nПериметр = " + rectangle.calculatePerimeter() + "\nПлощадь = "
                        + rectangle.calculateArea() + "\nЦвет обводки: " + rectangle.getBorderColor()
                        + "\nЦвет заполнения: " + rectangle.getInnerColor());
            } else if (figures[i] instanceof Triangular) {
                Triangular triangle = (Triangular) figures[i];
                System.out.println("\nТреугольник - △\nПериметр = " + triangle.calculatePerimeter()
                        + "\nПлощадь = " + triangle.calculateArea() + "\nЦвет обводки: "
                        + triangle.getBorderColor() + "\nЦвет заполнения: " + triangle.getInnerColor());
            }
        }
    }
}
