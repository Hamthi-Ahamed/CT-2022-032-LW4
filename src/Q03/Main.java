package Q03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter inner radius (ri): ");
        double ri = scanner.nextDouble();
        System.out.print("Enter outer radius (ro): ");
        double ro = scanner.nextDouble();

        Circle innerCircle = new Circle(ri);
        Circle outerCircle = new Circle(ro);
        double shadedArea = outerCircle.computeArea() - innerCircle.computeArea();

        System.out.println("Area of inner circle: " + innerCircle.computeArea());
        System.out.println("Area of outer circle: " + outerCircle.computeArea());
        System.out.println("Shaded Area: " + shadedArea);
    }
}
