// Sphere.java
public class Sphere extends Shape {
    // Attribute
    private double radius;
    
    // Constructor
    public Sphere(double radius) {
        this.radius = radius;
    }
    
    // Implement the abstract method from Shape
    @Override
    public double surface_area() {
        return 4 * Math.PI * radius * radius;
    }
    
    // Implement the abstract method from Shape
    @Override
    public double volume() {
        return (4.0 / 3.0) * Math.PI * radius * radius * radius;
    }
    
    // toString method
    @Override
    public String toString() {
        return String.format("Sphere - Surface Area: %.2f, Volume: %.2f", 
                           surface_area(), volume());
    }
}