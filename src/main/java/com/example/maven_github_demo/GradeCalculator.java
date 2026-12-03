
package com.example.maven_github_demo;

public class GradeCalculator {

    public static int calculateTotal(int m1, int m2, int m3) {
        return m1 + m2 + m3;
    }

    public static double calculateAverage(int m1, int m2, int m3) {
        return calculateTotal(m1, m2, m3) / 3.0;
    }

    public static boolean isPass(double average) {
        return average >= 40.0;
    }

    public static String getGrade(double average) {
        if (average >= 90) {
            return "A+";
        } else if (average >= 80) {
            return "A";
        } else if (average >= 70) {
            return "B";
        } else if (average >= 60) {
            return "C";
        } else if (average >= 40) {
            return "D";
        } else {
            return "FAIL";
        }
    }

    public static void main(String[] args) {
        int m1 = 75, m2 = 68, m3 = 82;

        int total = calculateTotal(m1, m2, m3);
        double average = calculateAverage(m1, m2, m3);

        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
        System.out.println("Result: " + (isPass(average) ? "PASS" : "FAIL"));
        System.out.println("Grade: " + getGrade(average));

        // Intentional reliability bug: possible null dereference
        String studentName = null;

        if (studentName.equals("Rohini")) {
            System.out.println("Student found");
        } else {
            System.out.println("Student not found");
        }
    }
}
