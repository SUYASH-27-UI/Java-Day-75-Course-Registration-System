import java.util.ArrayList;
import java.util.Scanner;

class Course {
    int id;
    String name;
    int capacity;

    Course(int id, String name, int capacity) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
    }
}

class Registration {
    String studentName;
    int courseId;

    Registration(String studentName, int courseId) {
        this.studentName = studentName;
        this.courseId = courseId;
    }
}

public class Main {

    static ArrayList<Course> courses = new ArrayList<>();
    static ArrayList<Registration> registrations =
        new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    static int nextCourseId = 101;

    static Course findCourse(int id) {
        for (Course course : courses) {
            if (course.id == id) {
                return course;
            }
        }

        return null;
    }

    static int countStudents(int courseId) {
        int count = 0;

        for (Registration r : registrations) {
            if (r.courseId == courseId) {
                count++;
            }
        }

        return count;
    }

    static void addCourse() {
        System.out.print("Enter course name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Course name cannot be empty!");
            return;
        }

        System.out.print("Enter course capacity: ");
        int capacity = sc.nextInt();
        sc.nextLine();

        if (capacity <= 0) {
            System.out.println("Invalid capacity!");
            return;
        }

        courses.add(
            new Course(nextCourseId, name, capacity)
        );

        System.out.println("Course added successfully!");
        System.out.println("Course ID: " + nextCourseId);

        nextCourseId++;
    }

    static void showCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }

        System.out.println("\n--- AVAILABLE COURSES ---");

        for (Course c : courses) {
            int enrolled = countStudents(c.id);

            System.out.println(
                "ID: " + c.id +
                " | Course: " + c.name +
                " | Enrolled: " + enrolled +
                "/" + c.capacity
            );
        }
    }

    static void registerStudent() {
        if (courses.isEmpty()) {
            System.out.println("Add a course first!");
            return;
        }

        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Student name cannot be empty!");
            return;
        }

        System.out.print("Enter course ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Course course = findCourse(id);

        if (course == null) {
            System.out.println("Course not found!");
            return;
        }

        for (Registration r : registrations) {
            if (r.studentName.equalsIgnoreCase(name)
                    && r.courseId == id) {
                System.out.println(
                    "Student already registered in this course!"
                );
                return;
            }
        }

        if (countStudents(id) >= course.capacity) {
            System.out.println("Course is full!");
            return;
        }

        registrations.add(new Registration(name, id));

        System.out.println("Registration successful!");
    }

    static void showRegistrations() {
        if (registrations.isEmpty()) {
            System.out.println("No registrations available.");
            return;
        }

        System.out.println("\n--- STUDENT REGISTRATIONS ---");

        for (Registration r : registrations) {
            Course course = findCourse(r.courseId);

            System.out.println(
                "Student: " + r.studentName +
                " | Course: " + course.name
            );
        }
    }

    static void mainMenu() {
        int choice;

        do {
            System.out.println(
                "\n===== COURSE REGISTRATION SYSTEM ====="
            );

            System.out.println("1. Add Course");
            System.out.println("2. View Courses");
            System.out.println("3. Register Student");
            System.out.println("4. View Registrations");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addCourse();
                    break;

                case 2:
                    showCourses();
                    break;

                case 3:
                    registerStudent();
                    break;

                case 4:
                    showRegistrations();
                    break;

                case 5:
                    System.out.println("System closed.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    public static void main(String[] args) {
        mainMenu();
        sc.close();
    }
}
