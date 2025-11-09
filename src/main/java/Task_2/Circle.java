package Task_2;

public class Circle implements ShapeandColours{

    private double radius;
    private String innerColor;
    private String borderColor;

    public Circle(double radius, String innerColor, String borderColor) {
        this.radius = radius;
        this.innerColor = innerColor;
        this.borderColor = borderColor;
    }

    @Override
    public double calculateArea() {
        return calculateCircleArea(radius);
    }

    @Override
    public double calculatePerimeter() {
        return calculateCirclePerimeter(radius);
    }

    @Override
    public String getInnerColor() {
        return innerColor;
    }

    @Override
    public String getBorderColor() {
        return borderColor;
    }

    public double getRadius() {
        return radius;
    }
}
