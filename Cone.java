// Cone.java
public class Cone extends Shape {
    // Attributes
    private double radius;
    private double height;
    
    // Constructor
    public Cone(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }
    
    // Implement the abstract method from Shape
    @Override
    public double surface_area() {
        // π × r × (r + slant_height)
        // slant_height = √(h² + r²)
        double slantHeight = Math.sqrt(height * height + radius * radius);
        return Math.PI * radius * (radius + slantHeight);
    }
    
    // Implement the abstract method from Shape
    @Override
    public double volume() {
        // (1/3) × π × r² × h
        return (1.0 / 3.0) * Math.PI * radius * radius * height;
    }
    
    // toString method
    @Override
    public String toString() {
        return String.format("Cone - Surface Area: %.2f, Volume: %.2f", 
                           surface_area(), volume());
    }
}