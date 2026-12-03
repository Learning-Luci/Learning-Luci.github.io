import java.util.Scanner;
public class StudentGradeMan
{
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
                } else {
                    result = "1.00";
                }
                break;
            default:
                result = null;
        }
        return result;
    }

    public static void displayResult(float a, float b, float c, char choice) {
        float avg = getAverage(a, b, c);
        String equiv = getEquiv(choice, avg);

        System.out.printf("Average is                  : %.2f\n", avg);
        if (choice == 'L' || choice == 'l') {
            System.out.println("Letter Grade is             : " + equiv);
        } else if (choice == 'N' || choice == 'n') {
            System.out.println("Numeric grade is            : " + equiv);
        } else {
            System.out.println("Invalid choice. Please enter L or N.");
        }
        System.out.println("Remarks                     : " + getRemark(avg));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("---------------------------------------------------------");
        System.out.println("Sample Output: ");
        System.out.println("---------------------------------------------------------");
        System.out.print("Student Number        :");
        String num = sc.nextLine();
        System.out.print("Student Name          :");
        String name = sc.nextLine();
        System.out.print("Course                :");
        String course = sc.nextLine();
        System.out.print("Year Level            :");
        String year = sc.nextLine();

        System.out.println("---------------------------------------------------------");
        System.out.println("Enter Grades: ");
        System.out.print("Grade 1               : ");
        float a = sc.nextFloat();
        System.out.print("Grade 2               : ");
        float b = sc.nextFloat();
        System.out.print("Grade 3               : ");
        float c = sc.nextFloat();
        System.out.println("---------------------------------------------------------");
        System.out.print("Display Letter Grade or Numeric Grade? [L|N]: ");
        char choice = sc.next().charAt(0);
        System.out.println();
        System.out.println();
        System.out.println("---------------------------------------------------------");
        System.out.println("Student Details: " + num + " " + course + " " + year);
        System.out.println("Full Name: " + name);
        System.out.println("---------------------------------------------------------");
        displayResult(a, b, c, choice);
        System.out.println("---------------------------------------------------------");
    }
}