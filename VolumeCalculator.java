import java.util.Scanner;

public class VolumeCalculator {
    // Sphere
    public static double calculateVolume(double radius) {
        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }

    // Cylinder
    public static double calculateVolume(double radius, double height) {
        return Math.PI * Math.pow(radius, 2) * height;
    }

    // Cone
    public static double calculateVolume(double radius, double height, boolean isCone) {
        return (1.0 / 3.0) * Math.PI * Math.pow(radius, 2) * height;
    }

    // Main
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose a shape to calculate volume:");
        System.out.println("1. Sphere");
        System.out.println("2. Cylinder");
        System.out.println("3. Cone");
        System.out.print("Enter your choice (1-3):\n");
        
        int choice = scanner.nextInt();
        
        if (choice == 1) {
            System.out.print("Enter the radius of the sphere:\n");
            double radius = scanner.nextDouble();
            System.out.printf("The volume of the sphere is: %.2f\n", calculateVolume(radius));
        } else if (choice == 2) {
            System.out.print("Enter the radius of the cylinder:\n");
            double radius = scanner.nextDouble();
            System.out.print("Enter the height of the cylinder:\n");
            double height = scanner.nextDouble();
            System.out.printf("The volume of the cylinder is: %.2f\n", calculateVolume(radius, height));
        } else if (choice == 3) {
            System.out.print("Enter the radius of the cone:\n");
            double radius = scanner.nextDouble();
            System.out.print("Enter the height of the cone:\n");
            double height = scanner.nextDouble();
            System.out.printf("The volume of the cone is: %.2f\n", calculateVolume(radius, height, true));
        } else {
            System.out.println("Invalid choice. Please enter a number between 1 and 3.");
        }
        
        scanner.close();
    }
}