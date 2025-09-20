import java.util.Scanner;

public class StudentReport {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            System.out.print("Enter student's full name: ");
            String studentName = scanner.nextLine();

            int[] marks = new int[3];
            String[] subjects = {"Mathematics", "Science", "English"};
            int total = 0;

            for (int i = 0; i < 3; i++) {
                marks[i] = readMark(scanner, subjects[i]);
                total += marks[i];
            }

            double average = total / 3.0;
            String grade = calculateGrade(average);

            System.out.println("\n--- Student Report Card ---");
            System.out.println("Name: " + studentName);
            for (int i = 0; i < 3; i++) {
                System.out.println(subjects[i] + ": " + marks[i]);
            }
            System.out.printf("Average Marks: %.2f%n", average);
            System.out.println("Grade: " + grade);
            System.out.println("----------------------------");
        }
    }

    // Method to validate marks input
    private static int readMark(Scanner scanner, String subject) {
        int mark;
        while (true) {
            System.out.print("Enter marks for " + subject + " (0-100): ");
            if (scanner.hasNextInt()) {
                mark = scanner.nextInt();
                if (mark >= 0 && mark <= 100) break;
            } else {
                scanner.next(); // discard invalid input
            }
            System.out.println("Invalid input! Please enter a number between 0 and 100.");
        }
        return mark;
    }

    // Method to calculate grade
    private static String calculateGrade(double avg) {
        if (avg >= 85) return "A+";
        else if (avg >= 70) return "A";
        else if (avg >= 55) return "B";
        else if (avg >= 40) return "C";
        else return "Fail";
    }
}
