package edu.ntu.dudko.lab5.service;

import edu.ntu.dudko.lab3.model.Student;

import java.util.List;
import java.util.Scanner;

public class StudentSearchApp {

    private final StudentService studentService;
    private final Scanner scanner;

    public StudentSearchApp() {
        this.studentService = new StudentService();
        this.scanner = new Scanner(System.in);
    }

    public void runSearchByBirthMonth() {
        System.out.println("=== Student Birth Month Search ===");
        System.out.print("Enter month number (1-12): ");

        int month = scanner.nextInt();

        if (month < 1 || month > 12) {
            System.out.println("Invalid month number!");
            return;
        }

        List<Student> students = studentService.getStudentsByBirthMonth(month);

        if (students.isEmpty()) {
            System.out.println("No students found for this month.");
        } else {
            System.out.println("\nStudents born in month " + month + ":");
            for (Student student : students) {
                displayStudentDetails(student);
            }
        }
    }

    private void displayStudentDetails(Student student) {
        System.out.println("----------------------------------------");
        System.out.println("Full Name: " + student.getFullName());
        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Birth Date: " + student.getBirthDate());
        System.out.println("Sex: " + student.getSex());
    }

    public static void main(String[] args) {
        StudentSearchApp app = new StudentSearchApp();
        app.runSearchByBirthMonth();
    }
}
