import java.util.InputMismatchException;
import java.util.Scanner;

public class StudentGradeMan {

    public static float getAverage(float a, float b, float c) {
        return (a + b + c) / 3;
    }

    public static String getRemark(float gradeavg) {
        if (gradeavg >= 60) {
            return "Passed";
        }
        return "Failed";
    }

    public static String getEquiv(char choice, float gradeavg) {
        String result;
        switch (choice) {
            case 'L': case 'l':
                if (gradeavg >= 90) {
                    result = "A";
                } else if (gradeavg >= 83) {
                    result = "B";
                } else if (gradeavg >= 75) {
                    result = "C";
                } else if (gradeavg >= 60) {
                    result = "D";
                } else {
                    result = "F";
                }
                break;
            case 'N': case 'n':
                if (gradeavg >= 96) {
                    result = "4.00";
                } else if (gradeavg >= 90) {
                    result = "3.50";
                } else if (gradeavg >= 84) {
                    result = "3.00";
                } else if (gradeavg >= 77) {
                    result = "2.50";
                } else if (gradeavg >= 70) {
                    result = "2.00";
                } else if (gradeavg >= 65) {
                    result = "1.50";
                } else if (gradeavg >= 60) {
                    result = "1.00";
                } else {
                    result = "0.00";
                }
                break;
            default:
                result = null;
        }
        return result;
    }

    public static void displayResult(float a, float b, float c, char choice) {
        // Round once so the printed average and the grade always agree
        float avg = Math.round(getAverage(a, b, c) * 100) / 100f;
        String equiv = getEquiv(choice, avg);

        System.out.printf("Average is                  : %.2f\n", avg);
        if (choice == 'L' || choice == 'l') {
            System.out.println("Letter Grade is             : " + equiv);
        } else {
            System.out.println("Numeric grade is            : " + equiv);
        }
        System.out.println("Remarks                     : " + getRemark(avg));
    }

    // Keeps asking until the user types a number from 0 to 100
    public static float readGrade(Scanner sc, String label) {
        while (true) {
            System.out.print(label);
            try {
                float g = sc.nextFloat();
                sc.nextLine();
                if (g >= 0 && g <= 100) {
                    return g;
                }
                System.out.println("Invalid grade! Enter a value from 0 to 100.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter numbers only.");
                sc.nextLine();
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("---------------------------------------------------------");
        System.out.print("Student Number        : ");
        String num = sc.nextLine();
        System.out.print("Student Name          : ");
        String name = sc.nextLine();
        System.out.print("Course                : ");
        String course = sc.nextLine();
        System.out.print("Year Level            : ");
        String year = sc.nextLine();

        System.out.println("---------------------------------------------------------");
        System.out.println("Enter Grades: ");
        float a = readGrade(sc, "Grade 1               : ");
        float b = readGrade(sc, "Grade 2               : ");
        float c = readGrade(sc, "Grade 3               : ");
        System.out.println("---------------------------------------------------------");

        char choice;
        do {
            System.out.print("Display Letter Grade or Numeric Grade? [L|N]: ");
            String input = sc.nextLine().trim();
            choice = input.isEmpty() ? ' ' : input.charAt(0);
            if ("LlNn".indexOf(choice) == -1) {
                System.out.println("Invalid choice. Please enter L or N.");
            }
        } while ("LlNn".indexOf(choice) == -1);

        System.out.println();
        System.out.println();
        System.out.println("---------------------------------------------------------");
        System.out.println("Student Details: " + num + " " + course + " " + year);
        System.out.println("Full Name: " + name);
        System.out.println("---------------------------------------------------------");
        displayResult(a, b, c, choice);
        System.out.println("---------------------------------------------------------");

        sc.close();
    }
}
