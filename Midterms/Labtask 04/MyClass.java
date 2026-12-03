package MyPackage;

public class MyClass {

    // Problem 1: Celsius to Fahrenheit
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 1.8) + 32;
    }

    // Problem 2: Even Number Checker
    public static String isEven(int number) {
        if (number % 2 == 0) {
            return number + " is Even";
        } else {
            return number + " is Odd";
        }
    }

    // Problem 3: Inches to Centimeters
    public static void inchesToCm(double inches) {
        double cm = inches * 2.4;
        System.out.println(inches + " inch(es) is equal to " + cm + " cm");
    }

    // Problem 4: Area of a Rectangle
    public static double rectangleArea(double length, double width) {
        return length * width;
    }

    // Problem 5: Recursive sum of a range of numbers
    public static int addRangeOfNumbers(int start, int end) {
        if (start > end) {
            return 0; // base case
        }
        return start + addRangeOfNumbers(start + 1, end);
    }
}
