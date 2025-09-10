public class AreaCalculator {
    public static void main(String[] args) {
        AreaCalculator calc = new AreaCalculator();
        // Test Circle
        System.out.println("Area of Circle (r=5): " + calc.area(5.0));
        // Test Rectangle
        System.out.println("Area of Rectangle (l=4, w=6): " + calc.area(4.0, 6.0));
        // Test Square
        System.out.println("Area of Square (s=4): " + calc.area(4));
    }

    // Area of Circle
    public double area(double radius) {
        return Math.PI * radius * radius;
    }

    // Area of Rectangle
    public double area(double length, double width) {
        return length * width;
    }

    // Area of Square
    public double area(int side) {
        return side * side;
    }
}

