
import java.util.ArrayList;
import java.util.Scanner;

// Course Class
class Course {
    String code;
    String title;
    String description;
    int capacity;
    String schedule;
    int registeredStudents;

    Course(String code, String title, String description,
           int capacity, String schedule) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.capacity = capacity;
        this.schedule = schedule;
        this.registeredStudents = 0;
    }

    void displayCourse() {
        System.out.println("\nCourse Code: " + code);
        System.out.println("Title: " + title);
        System.out.println("Description: " + description);
        System.out.println("Schedule: " + schedule);
        System.out.println("Available Slots: "
                + (capacity - registeredStudents));
    }
}

// Student Class
class Student {
    String studentId;
    String name;
    ArrayList<String> registeredCourses;

    Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        registeredCourses = new ArrayList<>();
    }
}

// Main Registration System
public class CourseRegistrationSystem {

    static ArrayList<Course> courses = new ArrayList<>();
    static Student student;

    // Display available courses
    static void displayCourses() {
        System.out.println("\n--- Available Courses ---");

        for (Course c : courses) {
            c.displayCourse();
        }
    }

    // Register for a course
    static void registerCourse(String code) {

        for (Course c : courses) {

            if (c.code.equalsIgnoreCase(code)) {

                if (student.registeredCourses.contains(c.code)) {
                    System.out.println("Already registered!");
                } else if (c.registeredStudents >= c.capacity) {
                    System.out.println("Course is full!");
                } else {
                    student.registeredCourses.add(c.code);
                    c.registeredStudents++;

                    System.out.println("Registration successful!");
                }

                return;
            }
        }

        System.out.println("Course not found!");
    }

    // Drop a course
    static void dropCourse(String code) {

        if (student.registeredCourses.remove(code.toUpperCase())) {

            for (Course c : courses) {
                if (c.code.equalsIgnoreCase(code)) {
                    c.registeredStudents--;
                    break;
                }
            }

            System.out.println("Course dropped successfully!");
        } else {
            System.out.println("You are not registered for this course!");
        }
    }

    // Display registered courses
    static void displayRegisteredCourses() {

        System.out.println("\n--- Registered Courses ---");

        if (student.registeredCourses.isEmpty()) {
            System.out.println("No courses registered.");
        } else {
            for (String code : student.registeredCourses) {
                System.out.println(code);
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Add courses to course database
        courses.add(new Course("C101", "Java Programming",
                "Learn Java basics", 3, "Monday 10 AM"));

        courses.add(new Course("C102", "Database Management",
                "Learn SQL and DBMS", 2, "Tuesday 11 AM"));

        courses.add(new Course("C103", "Web Development",
                "Learn HTML and CSS", 3, "Wednesday 2 PM"));

        // Student details
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        student = new Student(id, name);

        int choice;

        do {
            System.out.println("\n===== COURSE REGISTRATION =====");
            System.out.println("1. View Available Courses");
            System.out.println("2. Register for Course");
            System.out.println("3. Drop Course");
            System.out.println("4. View Registered Courses");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    displayCourses();
                    break;

                case 2:
                    System.out.print("Enter Course Code: ");
                    String registerCode = sc.nextLine();
                    registerCourse(registerCode);
                    break;

                case 3:
                    System.out.print("Enter Course Code to Drop: ");
                    String dropCode = sc.nextLine();
                    dropCourse(dropCode);
                    break;

                case 4:
                    displayRegisteredCourses();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
