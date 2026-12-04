package com.airtribe.learntrack;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.List;
import java.util.Scanner;

public class Main {
    private final StudentService studentService = new StudentService();
    private final CourseService courseService = new CourseService();
    private final EnrollmentService enrollmentService =
            new EnrollmentService(studentService, courseService);

    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Main app = new Main();
        app.run();
    }

    private void run() {
        boolean running = true;

        while (running) {
            printMainMenu();
            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1":
                        studentMenu();
                        break;
                    case "2":
                        courseMenu();
                        break;
                    case "3":
                        enrollmentMenu();
                        break;
                    case "4":
                        practiceSession();
                        break;
                    case "0":
                        System.out.println("Goodbye! Happy practicing.");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private void printMainMenu() {
        System.out.println("\n========== LearnTrack ==========");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Practice Session (seed sample data)");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private void studentMenu() throws InvalidInputException, EntityNotFoundException {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Deactivate Student");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    addStudent();
                    break;
                case "2":
                    listStudents();
                    break;
                case "3":
                    searchStudentById();
                    break;
                case "4":
                    updateStudent();
                    break;
                case "5":
                    deactivateStudent();
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void courseMenu() throws InvalidInputException, EntityNotFoundException {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Course Management ---");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Activate Course");
            System.out.println("4. Deactivate Course");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    addCourse();
                    break;
                case "2":
                    listCourses();
                    break;
                case "3":
                    activateCourse();
                    break;
                case "4":
                    deactivateCourse();
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void enrollmentMenu() throws InvalidInputException, EntityNotFoundException {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Enrollment Management ---");
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. View All Enrollments");
            System.out.println("3. View Enrollments for a Student");
            System.out.println("4. Mark Enrollment Completed");
            System.out.println("5. Mark Enrollment Cancelled");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    enrollStudent();
                    break;
                case "2":
                    listEnrollments();
                    break;
                case "3":
                    viewEnrollmentsByStudent();
                    break;
                case "4":
                    markEnrollmentStatus("COMPLETED");
                    break;
                case "5":
                    markEnrollmentStatus("CANCELLED");
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void addStudent() throws InvalidInputException {
        System.out.print("First name: ");
        String firstName = scanner.nextLine();
        System.out.print("Last name: ");
        String lastName = scanner.nextLine();
        System.out.print("Email (optional, press Enter to skip): ");
        String email = scanner.nextLine();
        System.out.print("Batch (e.g. Batch-2024): ");
        String batch = scanner.nextLine();

        Student s;
        if (email == null || email.trim().isEmpty()) {
            s = studentService.addStudent(firstName, lastName, batch);
        } else {
            s = studentService.addStudent(firstName, lastName, email, batch);
        }
        System.out.println("Student created: " + s);
        System.out.println("Display name: " + s.getDisplayName());
    }

    private void listStudents() {
        List<Student> list = studentService.listStudents();
        if (list.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("--- All Students ---");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }

    private void searchStudentById() throws EntityNotFoundException {
        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        Student s = studentService.findById(id);
        System.out.println("Found: " + s);
        System.out.println("Display name: " + s.getDisplayName());
    }

    private void updateStudent() throws EntityNotFoundException, InvalidInputException {
        System.out.print("Student ID to update: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("New first name (leave blank to keep): ");
        String firstName = scanner.nextLine();
        System.out.print("New last name (leave blank to keep): ");
        String lastName = scanner.nextLine();
        System.out.print("New email (leave blank to keep): ");
        String email = scanner.nextLine();
        System.out.print("New batch (leave blank to keep): ");
        String batch = scanner.nextLine();

        Student updated = studentService.updateStudent(id,
                firstName.trim().isEmpty() ? null : firstName,
                lastName.trim().isEmpty() ? null : lastName,
                email.trim().isEmpty() ? null : email,
                batch.trim().isEmpty() ? null : batch);
        System.out.println("Updated: " + updated);
    }

    private void deactivateStudent() throws EntityNotFoundException {
        System.out.print("Student ID to deactivate: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        studentService.deactivateStudent(id);
        System.out.println("Student deactivated.");
    }

    private void addCourse() throws InvalidInputException {
        System.out.print("Course name: ");
        String name = scanner.nextLine();
        System.out.print("Description: ");
        String desc = scanner.nextLine();
        System.out.print("Duration in weeks: ");
        int weeks = Integer.parseInt(scanner.nextLine().trim());

        Course c = courseService.addCourse(name, desc, weeks);
        System.out.println("Course created: " + c);
    }

    private void listCourses() {
        List<Course> list = courseService.listCourses();
        if (list.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        System.out.println("--- All Courses ---");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }

    private void activateCourse() throws EntityNotFoundException {
        System.out.print("Course ID to activate: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        courseService.activateCourse(id);
        System.out.println("Course activated.");
    }

    private void deactivateCourse() throws EntityNotFoundException {
        System.out.print("Course ID to deactivate: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        courseService.deactivateCourse(id);
        System.out.println("Course deactivated.");
    }

    private void enrollStudent() throws EntityNotFoundException, InvalidInputException {
        System.out.print("Student ID: ");
        int studentId = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Course ID: ");
        int courseId = Integer.parseInt(scanner.nextLine().trim());

        Enrollment e = enrollmentService.enroll(studentId, courseId);
        System.out.println("Enrollment created: " + e);
    }

    private void listEnrollments() {
        List<Enrollment> list = enrollmentService.listEnrollments();
        if (list.isEmpty()) {
            System.out.println("No enrollments found.");
            return;
        }
        System.out.println("--- All Enrollments ---");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }

    private void viewEnrollmentsByStudent() {
        System.out.print("Student ID: ");
        int studentId = Integer.parseInt(scanner.nextLine().trim());
        List<Enrollment> list = enrollmentService.findByStudentId(studentId);
        if (list.isEmpty()) {
            System.out.println("No enrollments found for this student.");
            return;
        }
        System.out.println("--- Enrollments for Student " + studentId + " ---");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }

    private void markEnrollmentStatus(String status) throws EntityNotFoundException {
        System.out.print("Enrollment ID: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        Enrollment e = enrollmentService.updateStatus(id, status);
        System.out.println("Updated: " + e);
    }

    private void practiceSession() throws InvalidInputException, EntityNotFoundException {
        System.out.println(">>> Seeding sample data for practice...");

        if (studentService.count() == 0) {
            studentService.addStudent("Alice", "Sharma", "alice@example.com", "Batch-2024");
            studentService.addStudent("Bob", "Verma", "Batch-2024");
            studentService.addStudent("Charlie", "Patel", "charlie@example.com", "Batch-2025");
            System.out.println("Added 3 sample students.");
        }

        if (courseService.count() == 0) {
            courseService.addCourse("Java Basics", "Core Java and OOP", 6);
            courseService.addCourse("Console UI Practice", 3);
            System.out.println("Added 2 sample courses.");
        }

        if (enrollmentService.count() == 0) {
            enrollmentService.enroll(1, 1);
            enrollmentService.enroll(2, 1);
            enrollmentService.enroll(3, 2);
            System.out.println("Created sample enrollments.");
        }

        System.out.println("Sample data ready. Explore the menus.");
    }
}
