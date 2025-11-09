package Task_2;

public class Triangular implements ShapeandColours {
    private double side1;
    private double side2;
    private double side3;
    private String innerColor;
    private String borderColor;

    public Triangular(double side1, double side2, double side3, String innerColor, String borderColor) {
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
        this.innerColor = innerColor;
        this.borderColor = borderColor;
    }

    @Override
    public double calculateArea() {
        return calculateTriangleArea(side1, side2, side3);
    }

    @Override
    public double calculatePerimeter() {
        return calculateTrianglePerimeter(side1, side2, side3);
    }

    @Override
    public String getInnerColor() {
        return innerColor;
    }

    @Override
    public String getBorderColor() {
        return borderColor;
    }

    public double getSide1() {
        return side1;
    }

    public double getSide2() {
        return side2;
    }

    public double getSide3() {
        return side3;
    }
}
