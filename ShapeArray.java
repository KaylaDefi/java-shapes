// ShapeArray.java
public class ShapeArray {
    public static void main(String[] args) {
        // Step 1 & 2 & 3: Instantiate one of each shape
        Sphere sphere = new Sphere(5.0);
        Cylinder cylinder = new Cylinder(3.0, 7.0);
        Cone cone = new Cone(4.0, 6.0);
        
        // Step 4: Store instances in an array named shapeArray
        Shape[] shapeArray = new Shape[3];
        shapeArray[0] = sphere;
        shapeArray[1] = cylinder;
        shapeArray[2] = cone;
        
        // Step 5: Loop through and print using toString
        System.out.println("Shape Information:");
        System.out.println("=================");
        for (Shape shape : shapeArray) {
            System.out.println(shape.toString());
        }
    }
}