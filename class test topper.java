
import java.util.Scanner;

class Student {

    String name;
    double marks;

    // Constructor to initialize student data
    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class TestTopper {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the total number of students: ");
        int totalStudents = scanner.nextInt();
        scanner.nextLine(); // Consume the leftover newline character

        // Validate that there is at least one student to evaluate
        if (totalStudents <= 0) {
            System.out.println("Invalid number of students.");
            scanner.close();
            return;
        }

        Student topper = null;

        // Loop to gather student information and track the highest score
        for (int i = 1; i <= totalStudents; i++) {
            System.out.println("\nRecording details for Student #" + i);
            System.out.print("Enter name: ");
            String name = scanner.nextLine();

            System.out.print("Enter test marks: ");
            double marks = scanner.nextDouble();
            scanner.nextLine(); // Consume the leftover newline character

            // Initialize the first student as the topper or compare subsequent entries
            if (topper == null || marks > topper.marks) {
                topper = new Student(name, marks);
            }
        }

        // Display the calculated results
        System.out.println("\n=================================");
        System.out.println("      CLASS TEST RESULTS         ");
        System.out.println("=================================");
        System.out.println("The Class Topper is: " + topper.name);
        System.out.println("Highest Marks Scored: " + topper.marks);
        System.out.println("=================================");

        scanner.close();
    }
}
