import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println("       STUDENT GRADE CALCULATOR     ");
        System.out.println("====================================");

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter marks for Java: ");
        double java = scanner.nextDouble();

        System.out.print("Enter marks for Database: ");
        double database = scanner.nextDouble();

        System.out.print("Enter marks for Web Development: ");
        double web = scanner.nextDouble();

        double total = java + database + web;
        double percentage = total / 3;

        String grade;

        if (percentage >= 90) {
            grade = "A+";
        } else if (percentage >= 80) {
            grade = "A";
        } else if (percentage >= 70) {
            grade = "B";
        } else if (percentage >= 60) {
            grade = "C";
        } else if (percentage >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }

        System.out.println("\n====================================");
        System.out.println("           RESULT SUMMARY           ");
        System.out.println("====================================");

        System.out.println("Student Name       : " + name);
        System.out.println("Java Marks         : " + java);
        System.out.println("Database Marks     : " + database);
        System.out.println("Web Development    : " + web);
        System.out.println("------------------------------------");
        System.out.println("Total Marks        : " + total + " / 300");
        System.out.printf("Percentage         : %.2f%%\n", percentage);
        System.out.println("Grade              : " + grade);

        if (percentage >= 50) {
            System.out.println("Result             : PASS");
        } else {
            System.out.println("Result             : FAIL");
        }

        System.out.println("====================================");
        System.out.println("       Thank you for using it!      ");
        System.out.println("====================================");

        scanner.close();
    }
}
