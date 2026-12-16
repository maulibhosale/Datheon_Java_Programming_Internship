
import java.util.HashMap;

public class Student {

    private int id;
    private String name;
    private HashMap<String, Double> grades;

    // Constructor
    public Student(int id, String name) {

        // Validate student ID
        if (id > 0) {
            this.id = id;
        }
        else {
            throw new IllegalArgumentException(
                    "Student ID must be positive!"
            );
        }

        // Validate student name
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        }
        else {
            throw new IllegalArgumentException(
                    "Student name cannot be empty!"
            );
        }

        grades = new HashMap<String, Double>();
    }

    // Getter for ID
    public int getId() {
        return id;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name with validation
    public void setName(String name) {

        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        }
        else {
            System.out.println("Name cannot be empty!");
        }
    }

    // Add subject marks
    public void addMarks(String subject, double marks) {

        // Validate subject name
        if (subject == null || subject.trim().isEmpty()) {
            System.out.println("Subject name cannot be empty!");
            return;
        }

        subject = subject.trim();

        // Check for duplicate subjects
        if (grades.containsKey(subject)) {
            System.out.println("Subject already exists!");
            return;
        }

        // Validate marks
        if (marks >= 0 && marks <= 100) {

            grades.put(subject, marks);

            System.out.println("Marks added successfully!");
        }
        else {
            System.out.println("Enter marks between 0-100!");
        }
    }

    // Getter for grades
    public HashMap<String, Double> getGrades() {
        return new HashMap<String, Double>(grades);
    }

    // Display student details
    public void displayStudent() {

        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);

        System.out.println("Subject Marks:");

        for (String subject : grades.keySet()) {

            System.out.println(
                    subject + " : " + grades.get(subject)
            );
        }
    }
}
