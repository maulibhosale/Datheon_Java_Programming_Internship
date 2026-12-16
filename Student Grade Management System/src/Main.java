
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        GradeManager manager = new GradeManager();

        int choice = 0;

        do {

            System.out.println("\n======================================");
            System.out.println("     STUDENT GRADE MANAGEMENT SYSTEM");
            System.out.println("======================================");

            System.out.println("1. Add Student");
            System.out.println("2. Record Marks");
            System.out.println("3. Search Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Calculate Class Average");
            System.out.println("6. Calculate Class Median");
            System.out.println("7. Generate Report Card");
            System.out.println("8. Exit");

            System.out.println("======================================");

            System.out.print("Enter your choice: ");

            // Validate menu input
            if (!sc.hasNextInt()) {

                System.out.println("Please enter a valid number!");

                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // 1. Add Student
                case 1: {

                    System.out.print("Enter Student ID: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Student ID!");
                        sc.nextLine();
                        break;
                    }

                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    try {

                        Student student = new Student(id, name);

                        manager.addStudent(student);

                    }
                    catch (IllegalArgumentException e) {

                        System.out.println(e.getMessage());
                    }

                    break;
                }

                // 2. Record Marks
                case 2: {

                    System.out.print("Enter Student ID: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Student ID!");
                        sc.nextLine();
                        break;
                    }

                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Subject Name: ");
                    String subject = sc.nextLine();

                    System.out.print("Enter Marks (0-100): ");

                    if (!sc.hasNextDouble()) {
                        System.out.println("Please enter valid marks!");
                        sc.nextLine();
                        break;
                    }

                    double marks = sc.nextDouble();
                    sc.nextLine();

                    manager.recordMarks(id, subject, marks);

                    break;
                }

                // 3. Search Student
                case 3: {

                    System.out.print("Enter Student ID: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Student ID!");
                        sc.nextLine();
                        break;
                    }

                    int id = sc.nextInt();
                    sc.nextLine();

                    Student student = manager.findStudent(id);

                    if (student != null) {

                        System.out.println("\nStudent Found!");

                        student.displayStudent();

                        System.out.printf("GPA: %.2f / 10.00%n",
                                manager.calculateGPA(student));
                    }
                    else {
                        System.out.println("Student not found!");
                    }

                    break;
                }

                // 4. Display All Students
                case 4: {

                    manager.displayAllStudents();

                    break;
                }

                // 5. Calculate Class Average
                case 5: {

                    double average = manager.calculateClassAverage();

                    System.out.printf("Class Average GPA: %.2f%n",
                            average);

                    break;
                }

                // 6. Calculate Class Median
                case 6: {

                    double median = manager.calculateClassMedian();

                    System.out.printf("Class Median GPA: %.2f%n",
                            median);

                    break;
                }

                // 7. Generate Report Card
                case 7: {

                    System.out.print("Enter Student ID: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Student ID!");
                        sc.nextLine();
                        break;
                    }

                    int id = sc.nextInt();
                    sc.nextLine();

                    manager.generateReportCard(id);

                    break;
                }

                // 8. Exit
                case 8: {

                    System.out.println("\nThank you for using");
                    System.out.println("Student Grade Management System!");

                    break;
                }

                default: {

                    System.out.println("Invalid choice!");
                    System.out.println("Please enter a number between 1-8.");

                    break;
                }
            }

        } while (choice != 8);

        sc.close();
    }
}
