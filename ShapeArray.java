public class ShapeArray {

    public static void main(String[] args) {

        Shape s1 = new Sphere(5);
        Shape s2 = new Cylinder(3, 7);
        Shape s3 = new Cone(4, 6);

        Shape[] shapeArray = { s1, s2, s3 };

        for (Shape s : shapeArray) {
            System.out.println(s.toString());
            System.out.println();
        }
    }
}
