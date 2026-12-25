
import java.util.Scanner;

public class StudentReportGenerator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Student details
        System.out.println("==================================");
        System.out.println("       STUDENT REPORT GENERATOR");
        System.out.println("==================================");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();

        System.out.print("Enter Class: ");
        sc.nextLine();
        String studentClass = sc.nextLine();

        // Subjects
        String[] subjects = {
            "Java",
            "DBMS",
            "Cyber Security",
            "Mathematics",
            "Software Engineering"
        };

        int[] marks = new int[5];

        int total = 0;

        // Enter marks
        System.out.println("\nEnter Marks (out of 100):");

        for (int i = 0; i < subjects.length; i++) {

            System.out.print(subjects[i] + ": ");
            marks[i] = sc.nextInt();

            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid marks! Enter again.");
                i--;
                continue;
            }

            total = total + marks[i];
        }

        // Calculate percentage
        double percentage = total / 5.0;

        // Calculate grade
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

        // Pass or Fail
        boolean pass = true;

        for (int i = 0; i < marks.length; i++) {
            if (marks[i] < 33) {
                pass = false;
                break;
            }
        }

        // Display report
        System.out.println("\n==================================");
        System.out.println("          STUDENT REPORT");
        System.out.println("==================================");

        System.out.println("Student Name : " + name);
        System.out.println("Roll Number  : " + rollNo);
        System.out.println("Class        : " + studentClass);

        System.out.println("----------------------------------");
        System.out.println("Subject              Marks");
        System.out.println("----------------------------------");

        for (int i = 0; i < subjects.length; i++) {
            System.out.printf("%-22s %d/100%n",
                    subjects[i], marks[i]);
        }

        System.out.println("----------------------------------");
        System.out.println("Total Marks : " + total + "/500");
        System.out.println("Percentage  : " + percentage + "%");
        System.out.println("Grade       : " + grade);

        if (pass) {
            System.out.println("Result      : PASS");
        } else {
            System.out.println("Result      : FAIL");
        }

        System.out.println("==================================");
        System.out.println("       REPORT GENERATED!");
        System.out.println("==================================");

        sc.close();
    }
}
