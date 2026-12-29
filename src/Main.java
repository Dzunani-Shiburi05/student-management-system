
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        boolean running = true;

        while (running) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Register New Student");
            System.out.println("2. View All Students");
            System.out.println("3. View Student Details");
            System.out.println("9. Display Total Students");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();

            switch (choice) {

                case "1":

                    try {
                        System.out.print("Enter first name: ");
                        String firstName = scanner.nextLine();

                        System.out.print("Enter last name: ");
                        String lastName = scanner.nextLine();

                        System.out.print("Enter age: ");
                        int age = Integer.parseInt(
                                scanner.nextLine().trim()
                        );

                        System.out.print("Enter email: ");
                        String email = scanner.nextLine();

                        System.out.print("Enter course: ");
                        String course = scanner.nextLine();

                        Student student = new Student(
                                firstName,
                                lastName,
                                age,
                                email,
                                course
                        );

                        manager.addStudent(student);

                        System.out.println("Student registered successfully!");

                    } catch (NumberFormatException e) {

                        System.out.println("Invalid age. Please enter a number.");

                    } catch (IllegalArgumentException e) {

                        System.out.println(e.getMessage());
                    }

                    break;

                case "2":

                    if (manager.getStudents().isEmpty()) {
                        System.out.println("No students registered.");
                    } else {

                        for (Student student : manager.getStudents()) {
                            printStudent(student);
                        }
                    }

                    break;


                case "3":

                    try {
                        System.out.print("Enter Student ID: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());

                        Student student = manager.findById(id);

                        if (student == null) {                  // nobody found
                            System.out.println("Student not found.");
                        } else {                                // safe to use student
                            printStudent(student);

                            if (student.getSubjects().isEmpty()) {
                                System.out.println("No marks captured yet.");
                            } else {
                                System.out.println("\nStudent Marks:");
                                student.printSubjects();
                            }
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID. Please enter a number.");
                    }

                    break;

                case "9":

                    System.out.println("Total Students: " + manager.getTotalStudents());

                    break;

                case "0":

                    running = false;
                    System.out.println("Exiting Student Management System.");

                    break;

                default:

                    System.out.println("Invalid choice. Try again.");
            }

        }

        scanner.close();

    }
    private static void printStudent(Student student) {

        System.out.println("\n----------------------------");
        System.out.println("Student ID: " + student.getStudentID());
        System.out.println("Full Name: " + student.getFirstName()
                + " " + student.getLastName());
        System.out.println("Age: " + student.getAge());
        System.out.println("Email: " + student.getEmail());
        System.out.println("Course: " + student.getCourse());
        System.out.println("3. View Student Details");
        System.out.println("----------------------------");


    }

}
