import java.util.InputMismatchException;
import java.util.Scanner;

import MyPackage.MyClass;

//Responsible for the user interface and menu options
public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = -1;

        do {
            System.out.println("---------------------------------------------");
            System.out.println("          M E N U   O P T I O N S");
            System.out.println("---------------------------------------------");
            System.out.println("[1] - Temperature Converter");
            System.out.println("[2] - Even Number Checker");
            System.out.println("[3] - Inches to Centimeter Converter");
            System.out.println("[4] - Area of a Rectangle");
            System.out.println("[5] - Add Range of Numbers");
            System.out.println("[0] - Exit");
            System.out.print("Enter your Choice: ");

            try {
                choice = sc.nextInt();
                // Call the appropriate method based on user choice.
                switch (choice) {
                    case 1:
                        System.out.print("Enter temperature in Celsius: ");
                        double c = sc.nextDouble();
                        System.out.println(c + " C = " + MyClass.celsiusToFahrenheit(c) + " F");
                        break;
                    case 2:
                        System.out.print("Enter a number: ");
                        int n = sc.nextInt();
                        System.out.println(MyClass.isEven(n));
                        break;
                    case 3:
                        System.out.print("Enter inches: ");
                        double in = sc.nextDouble();
                        MyClass.inchesToCm(in);
                        break;
                    case 4:
                        System.out.print("Enter length: ");
                        double l = sc.nextDouble();
                        System.out.print("Enter width: ");
                        double w = sc.nextDouble();
                        System.out.println("The area of the rectangle is: " + MyClass.rectangleArea(l, w));
                        break;
                    case 5:
                        System.out.print("Start Num: ");
                        int start = sc.nextInt();
                        System.out.print("End Num: ");
                        int end = sc.nextInt();
                        System.out.println("The sum of the number between " + start + " and " + end
                                + " is: " + MyClass.addRangeOfNumbers(start, end));
                        break;
                    case 0:
                        System.out.println("Exiting program. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice! Please enter a number between 0-5.");
                }
            // Handle invalid inputs.
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter numbers only.");
                sc.nextLine();
                choice = -1;
            }
            System.out.println();
        // Loop until the user chooses to exit.
        } while (choice != 0);

        sc.close();
    }
}
