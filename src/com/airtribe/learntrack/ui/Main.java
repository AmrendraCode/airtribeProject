package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
//PR
        Scanner sc = new Scanner(System.in);
        StudentService studentService = new StudentService();

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Exit");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        System.out.print("First Name: ");
                        String firstName = sc.nextLine();

                        System.out.print("Last Name: ");
                        String lastName = sc.nextLine();

                        int id = IdGenerator.getNextStudentId();

                        Student student = new Student(id, firstName, lastName, "Batch-A");
                        studentService.addStudent(student);

                        System.out.println("Student added!");
                        break;

                    case 2:
                        for (Student s : studentService.getAllStudents()) {
                            System.out.println(s.getDisplayName());
                        }
                        break;

                    case 3:
                        System.exit(0);

                    default:
                        System.out.println("Invalid option!");
                }

            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
            }
        }
    }
}
