// Cylinder.java
public class Cylinder extends Shape {
    // Attributes
    private double radius;
    private double height;
    
    // Constructor
    public Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }
    
    // Implement the abstract method from Shape
    @Override
    public double surface_area() {
        // 2πrh + 2πr² (curved surface + two circular ends)
        return 2 * Math.PI * radius * height + 2 * Math.PI * radius * radius;
    }
    
    // Implement the abstract method from Shape
    @Override
    public double volume() {
        // πr²h
        return Math.PI * radius * radius * height;
    }
    
    // toString method
    @Override
    public String toString() {
        return String.format("Cylinder - Surface Area: %.2f, Volume: %.2f", 
                           surface_area(), volume());
    }
}