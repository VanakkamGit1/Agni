public class HelloWorld {
    // The main method is the entry point for all Java applications.
    public static void main(String[] args) {
        // The println() method prints a line of text to the console.
        System.out.println("Hello, World!");
    }
}
this is my second commit 
// Import the Scanner class to read user input.
import java.util.Scanner;

public class CircleArea {
    public static void main(String[] args) {
        // Create a Scanner object to read input from the console.
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter the radius of the circle.
        System.out.print("Enter the radius of the circle: ");

        // Read the user's input as a double.
        double radius = scanner.nextDouble();

        // Calculate the area using the formula A = π * r².
        // Use Math.PI for a precise value of pi.
        double area = Math.PI * radius * radius;

        // Print the result to the console.
        System.out.println("The area of the circle with radius " + radius + " is " + area);

        // Close the scanner to prevent resource leaks.
        scanner.close();
    }
}
:wq!


