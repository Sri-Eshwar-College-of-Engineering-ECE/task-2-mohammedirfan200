package Elearning;

public class User {

    String name;
    String role;

    public User(String name, String role) {
        this.name = name;
        this.role = role;
    }

    public void displayUser() {
        System.out.println("User Name: " + name);
        System.out.println("Role: " + role);
    }
}