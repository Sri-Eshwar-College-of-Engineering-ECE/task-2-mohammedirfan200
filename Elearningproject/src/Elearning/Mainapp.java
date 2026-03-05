package Elearning;

import java.util.Scanner;

public class Mainapp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CourseManager manager = new CourseManager();

        int choice;

        do {

            System.out.println("\n===== E-Learning Dashboard =====");
            System.out.println("1. Admin");
            System.out.println("2. Instructor");
            System.out.println("3. Student");
            System.out.println("4. Exit");
            System.out.print("Select Role: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Admin Name: ");
                    String adminName = sc.nextLine();

                    User admin = new User(adminName, "Admin");
                    admin.displayUser();

                    System.out.print("Enter course name to add: ");
                    String course = sc.nextLine();

                    manager.addCourse(course);
                    break;

                case 2:
                    System.out.print("Enter Instructor Name: ");
                    String instructorName = sc.nextLine();

                    User instructor = new User(instructorName, "Instructor");
                    instructor.displayUser();

                    manager.viewCourses();
                    break;

                case 3:
                    System.out.print("Enter Student Name: ");
                    String studentName = sc.nextLine();

                    User student = new User(studentName, "Student");
                    student.displayUser();

                    manager.viewCourses();

                    System.out.print("Select course number to enroll: ");
                    int index = sc.nextInt();

                    manager.enrollCourse(index - 1);
                    break;

                case 4:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        sc.close();
    }
}