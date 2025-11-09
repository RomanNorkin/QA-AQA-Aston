package Task_2;

public class Rectangle implements ShapeandColours{
    private double width;
    private double height;
    private String innerColor;
    private String borderColor;

    public Rectangle(double width, double height, String innerColor, String borderColor) {
        this.width = width;
        this.height = height;
        this.innerColor = innerColor;
        this.borderColor = borderColor;
    }

    @Override
    public double calculateArea() {
        return calculateRectangleArea(width, height);
    }

    @Override
    public double calculatePerimeter() {
        return calculateRectanglePerimeter(width, height);
    }

    @Override
    public String getInnerColor() {
        return innerColor;
    }

    @Override
    public String getBorderColor() {
        return borderColor;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}
