import java.util.Scanner;

public class AreaOfTriangleGeometry {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter three coordinates for triangle:");
        // read the coordinates of the triangle vertices
        double x1 = input.nextDouble();
        double y1 = input.nextDouble();
        double x2 = input.nextDouble();
        double y2 = input.nextDouble();
        double x3 = input.nextDouble();
        double y3 = input.nextDouble();

        //calculate the length of sides
        double side1 = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        double side2 = Math.sqrt(Math.pow(x3 - x2, 2) + Math.pow(y3 - y2, 2));
        double side3 = Math.sqrt(Math.pow(x1 - x3, 2) + Math.pow(y1 - y3, 2));
        
        // calculate the perimeter
        double perimeter = (side1 + side2 + side3);

        // calculate the area of triangle
        double s = perimeter / 2;
        double area = Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));

        //display results
        System.out.printf("The area of the triangle is: %.2f\n", area);
    }
}
