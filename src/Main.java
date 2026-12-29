import java.util.Scanner;
import java.util.ArrayList;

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
            System.out.println("4. Update Student Information");
            System.out.println("5. Delete Student");
            System.out.println("6. Search Students");
            System.out.println("7. Manage Academic Marks");
            System.out.println("8. View Academic Performance");
            System.out.println("9. Display Total Students");
            System.out.println("10. Sort Students by Surname");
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
                        int age = Integer.parseInt(scanner.nextLine().trim());

                        System.out.print("Enter email: ");
                        String email = scanner.nextLine();

                        System.out.print("Enter course: ");
                        String course = scanner.nextLine();

                        Student student = new Student(firstName, lastName, age, email, course);

                        manager.addStudent(student);

                        System.out.println("Student registered successfully.");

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
                        System.out.println("\n===== ALL STUDENTS =====");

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

                        if (student == null) {
                            System.out.println("Student not found.");
                        } else {
                            printStudent(student);

                            if (student.getSubjects().isEmpty()) {
                                System.out.println("No marks captured yet.");
                            } else {
                                System.out.println("\n===== ACADEMIC MARKS =====");
                                student.printSubjects();
                            }
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID. Please enter a number.");
                    }
                    break;

                case "4":
                    try {
                        System.out.print("Enter Student ID: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());

                        Student student = manager.findById(id);

                        if (student == null) {
                            System.out.println("Student not found.");
                            break;
                        }

                        System.out.println("\nPress Enter to keep the current information.");

                        System.out.print("First Name (" + student.getFirstName() + "): ");
                        String firstName = scanner.nextLine();

                        System.out.print("Last Name (" + student.getLastName() + "): ");
                        String lastName = scanner.nextLine();

                        System.out.print("Age (" + student.getAge() + "): ");
                        String ageInput = scanner.nextLine();

                        System.out.print("Email (" + student.getEmail() + "): ");
                        String email = scanner.nextLine();

                        System.out.print("Course (" + student.getCourse() + "): ");
                        String course = scanner.nextLine();

                        if (!firstName.trim().isEmpty()) {
                            student.setFirstName(firstName);
                        }

                        if (!lastName.trim().isEmpty()) {
                            student.setLastName(lastName);
                        }

                        if (!ageInput.trim().isEmpty()) {
                            student.setAge(Integer.parseInt(ageInput.trim()));
                        }

                        if (!email.trim().isEmpty()) {
                            student.setEmail(email);
                        }

                        if (!course.trim().isEmpty()) {
                            student.setCourse(course);
                        }

                        System.out.println("Student information updated successfully.");
                        printStudent(student);

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter a number for ID or age.");
                        System.out.println("Update stopped. Changes entered before this error were saved.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                        System.out.println("Update stopped. Changes entered before this error were saved.");
                    }
                    break;

                case "5":
                    try {
                        System.out.print("Enter Student ID: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());

                        Student student = manager.findById(id);

                        if (student == null) {
                            System.out.println("Student not found.");
                            break;
                        }

                        printStudent(student);

                        System.out.print("Are you sure? (y/n): ");
                        String answer = scanner.nextLine();

                        if (answer.trim().equalsIgnoreCase("y")) {
                            manager.deleteStudent(id);
                            System.out.println("Student deleted successfully.");
                        } else {
                            System.out.println("Deletion cancelled.");
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID. Please enter a number.");
                    }
                    break;

                case "6":
                    System.out.println("\n===== SEARCH STUDENTS =====");
                    System.out.println("1. Search by Student ID");
                    System.out.println("2. Search by First Name");
                    System.out.println("3. Search by Last Name");
                    System.out.println("4. Search by Course");

                    System.out.print("Enter search choice: ");
                    String searchChoice = scanner.nextLine();

                    switch (searchChoice) {

                        case "1":
                            try {
                                System.out.print("Enter Student ID: ");
                                int id = Integer.parseInt(scanner.nextLine().trim());

                                Student student = manager.findById(id);

                                if (student == null) {
                                    System.out.println("Student not found.");
                                } else {
                                    printStudent(student);
                                }

                            } catch (NumberFormatException e) {
                                System.out.println("Invalid ID. Please enter a number.");
                            }
                            break;

                        case "2":
                            System.out.print("Enter first name: ");
                            String name = scanner.nextLine().trim();

                            printResults(manager.searchByFirstName(name));
                            break;

                        case "3":
                            System.out.print("Enter last name: ");
                            String lastN = scanner.nextLine().trim();

                            printResults(manager.searchByLastName(lastN));
                            break;

                        case "4":
                            System.out.print("Enter course: ");
                            String courses = scanner.nextLine().trim();

                            printResults(manager.searchByCourse(courses));
                            break;

                        default:
                            System.out.println("Invalid search choice.");
                    }
                    break;

                case "7":
                    System.out.println("\n===== MANAGE ACADEMIC MARKS =====");

                    try {
                        System.out.print("Enter Student ID: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());

                        Student student = manager.findById(id);

                        if (student == null) {
                            System.out.println("Student not found.");
                            break;
                        }

                        System.out.println("\n1. Add subject mark");
                        System.out.println("2. Update subject mark");

                        System.out.print("Enter your choice: ");
                        String markChoice = scanner.nextLine();

                        switch (markChoice) {

                            case "1":
                                System.out.print("Enter subject name: ");
                                String name = scanner.nextLine().trim();

                                System.out.print("Enter mark: ");
                                double mark = Double.parseDouble(scanner.nextLine().trim());

                                student.addSubject(name, mark);

                                System.out.println("Subject mark added successfully.");
                                break;

                            case "2":
                                System.out.print("Enter subject name: ");
                                String subjectName = scanner.nextLine().trim();

                                System.out.print("Enter new mark: ");
                                double newMark = Double.parseDouble(scanner.nextLine().trim());

                                student.updateMark(subjectName, newMark);

                                System.out.println("Subject mark updated successfully.");
                                break;

                            default:
                                System.out.println("Invalid choice.");
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter a valid number.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }

                    break;

                case "8":
                    System.out.println("\n===== ACADEMIC PERFORMANCE =====");

                    try {
                        System.out.print("Enter Student ID: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());

                        Student student = manager.findById(id);

                        if (student == null) {
                            System.out.println("Student not found.");
                            break;
                        }

                        ArrayList<Subject> subjects = student.getSubjects();

                        if (subjects.isEmpty()) {
                            System.out.println("No marks captured yet.");
                            break;
                        }

                        System.out.println("\nStudent: " + student.getFirstName()
                                + " " + student.getLastName());

                        System.out.println("\n===== SUBJECT MARKS =====");

                        for (Subject subject : subjects) {
                            System.out.println(subject);
                        }

                        double average = GradeCalculator.average(subjects);
                        double highest = GradeCalculator.highest(subjects);
                        double lowest = GradeCalculator.lowest(subjects);
                        String category = GradeCalculator.category(average);

                        System.out.printf("%nAverage: %.2f%%%n", average);
                        System.out.printf("Highest Mark: %.2f%%%n", highest);
                        System.out.printf("Lowest Mark: %.2f%%%n", lowest);
                        System.out.println("Category: " + category);

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID. Please enter a number.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }

                    break;


                case "9":
                    System.out.println("Total Students: " + manager.getTotalStudents());
                    break;

                case "0":
                    running = false;
                    System.out.println("Exiting Student Management System...");
                    break;

                case "10":
                    System.out.println("\n===== STUDENTS SORTED BY SURNAME =====");

                    ArrayList<Student> sortedStudents = manager.getStudentsSortedBySurname();

                    printResults(sortedStudents);

                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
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
        System.out.println("----------------------------");
    }

    private static void printResults(ArrayList<Student> results) {

        if (results.isEmpty()) {
            System.out.println("No matching students found.");
        } else {
            System.out.println("\n===== SEARCH RESULTS =====");

            for (Student student : results) {
                printStudent(student);
            }
        }
    }
}