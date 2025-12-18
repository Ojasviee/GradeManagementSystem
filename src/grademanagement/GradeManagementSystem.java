package grademanagement;

import java.util.ArrayList;
import java.util.Scanner;

public class GradeManagementSystem {

    private static final String[] SUBJECTS = {
        "Mathematics", "Science", "English", "History", "Computer"
    };

    private static ArrayList<StudentGrade> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        boolean running = true;

        while (running) {
            System.out.println("\n=== GRADE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student Marks");
            System.out.println("2. View All Students");
            System.out.println("3. Calculate Averages");
            System.out.println("4. Find Top Performers");
            System.out.println("5. Generate Report");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = getValidInt(1, 6);

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> calculateAverages();
                case 4 -> findTopPerformers();
                case 5 -> ReportGenerator.generatePerformanceReport(students, SUBJECTS);
                case 6 -> {
                    running = false;
                    System.out.println("Thank you for using Grade Management System!");
                }
            }
        }
    }

    private static void addStudent() {
        System.out.println("\n=== ADD STUDENT MARKS ===");
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        double[] marks = new double[SUBJECTS.length];

        System.out.println("\nEnter marks for 5 subjects (out of 100):");
        for (int i = 0; i < SUBJECTS.length; i++) {
            System.out.print(SUBJECTS[i] + ": ");
            marks[i] = getValidMark();
        }

        students.add(new StudentGrade(name, marks));
        System.out.println("✅ Student marks added successfully!");
    }

    private static void viewStudents() {
        System.out.println("\n=== ALL STUDENTS ===");

        System.out.printf("%-20s", "Student Name");
        for (String s : SUBJECTS) {
            System.out.printf("%-12s", s);
        }
        System.out.printf("%-10s%n", "Average");
        System.out.println("-".repeat(100));

        for (StudentGrade s : students) {
            double avg = GradeCalculator.calculateAverage(s.marks);

            System.out.printf("%-20s", s.name);
            for (double m : s.marks) {
                System.out.printf("%-12.2f", m);
            }
            System.out.printf("%-10.2f%n", avg);
        }
    }

    private static void calculateAverages() {
        System.out.println("\n=== STUDENT AVERAGES ===");
        for (StudentGrade s : students) {
            double avg = GradeCalculator.calculateAverage(s.marks);
            System.out.printf("%-15s : Average = %.2f, Grade = %s%n",
                    s.name, avg, GradeCalculator.getGrade(avg));
        }
    }

    private static void findTopPerformers() {
        System.out.println("\n🏆 TOP PERFORMERS:");
        students.stream()
                .sorted((a, b) -> Double.compare(
                        GradeCalculator.calculateAverage(b.marks),
                        GradeCalculator.calculateAverage(a.marks)))
                .forEach(s -> System.out.printf(
                        "%s - Average: %.2f%n",
                        s.name,
                        GradeCalculator.calculateAverage(s.marks)));
    }

    private static int getValidInt(int min, int max) {
        while (true) {
            try {
                int val = Integer.parseInt(scanner.nextLine());
                if (val >= min && val <= max) return val;
            } catch (Exception ignored) {}
            System.out.print("Enter valid choice (" + min + "-" + max + "): ");
        }
    }

    private static double getValidMark() {
        while (true) {
            try {
                double mark = Double.parseDouble(scanner.nextLine());
                if (mark >= 0 && mark <= 100) return mark;
            } catch (Exception ignored) {}
            System.out.print("Marks must be between 0 and 100: ");
        }
    }
}
