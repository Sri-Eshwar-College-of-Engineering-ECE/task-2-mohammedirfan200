package Elearning;

import java.util.ArrayList;

public class CourseManager {

    ArrayList<String> courses = new ArrayList<>();

    public void addCourse(String course) {
        courses.add(course);
        System.out.println("Course added successfully.");
    }

    public void viewCourses() {

        if (courses.isEmpty()) {
            System.out.println("No courses available.");
        } else {
            System.out.println("Available Courses:");

            for (int i = 0; i < courses.size(); i++) {
                System.out.println((i + 1) + ". " + courses.get(i));
            }
        }
    }

    public void enrollCourse(int index) {

        if (index >= 0 && index < courses.size()) {
            System.out.println("You enrolled in: " + courses.get(index));
        } else {
            System.out.println("Invalid course selection.");
        }
    }
}