package grademanagement;

import java.util.ArrayList;

public class ReportGenerator {

    public static void generatePerformanceReport(ArrayList<StudentGrade> students, String[] subjects) {

        System.out.println("\n=== PERFORMANCE REPORT ===");
        System.out.println("Total Students: " + students.size());

        double[] subjectTotals = new double[subjects.length];

        int a = 0, b = 0, c = 0, d = 0, f = 0;

        for (StudentGrade s : students) {
            double avg = GradeCalculator.calculateAverage(s.marks);

            for (int i = 0; i < subjects.length; i++) {
                subjectTotals[i] += s.marks[i];
            }

            switch (GradeCalculator.getGrade(avg)) {
                case "A": a++; break;
                case "B": b++; break;
                case "C": c++; break;
                case "D": d++; break;
                case "F": f++; break;
            }
        }

        System.out.println("\n📊 SUBJECT AVERAGES:");
        for (int i = 0; i < subjects.length; i++) {
            System.out.printf("• %s: %.2f%n", subjects[i], subjectTotals[i] / students.size());
        }

        System.out.println("\n📈 GRADE DISTRIBUTION:");
        System.out.println("• A Grade: " + a + " students");
        System.out.println("• B Grade: " + b + " students");
        System.out.println("• C Grade: " + c + " students");
        System.out.println("• D Grade: " + d + " students");
        System.out.println("• F Grade: " + f + " students");
    }
}
