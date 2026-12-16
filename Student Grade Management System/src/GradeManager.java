
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class GradeManager {

    private ArrayList<Student> students;

    // Constructor
    public GradeManager() {
        students = new ArrayList<Student>();
    }

    // 1. Add student
    public void addStudent(Student student) {

        // Check duplicate student ID
        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getId() == student.getId()) {

                System.out.println("Student ID already exists!");
                return;
            }
        }

        students.add(student);

        System.out.println("Student added successfully!");
    }

    // 2. Find student using ID
    public Student findStudent(int id) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getId() == id) {
                return students.get(i);
            }
        }

        return null;
    }

    // 3. Record marks
    public void recordMarks(int id, String subject, double marks) {

        Student student = findStudent(id);

        if (student != null) {
            student.addMarks(subject, marks);
        }
        else {
            System.out.println("Student not found!");
        }
    }

    // 4. Calculate individual GPA
    public double calculateGPA(Student student) {

        HashMap<String, Double> grades = student.getGrades();

        // Check whether marks are available
        if (grades.size() == 0) {
            return 0.0;
        }

        double total = 0;

        for (String subject : grades.keySet()) {

            total = total + grades.get(subject);
        }

        // Calculate average marks
        double average = total / grades.size();

        // Convert average marks into 10-point GPA
        double gpa = average / 10;

        return gpa;
    }

    // 5. Calculate class average GPA
    public double calculateClassAverage() {

        if (students.size() == 0) {
            return 0.0;
        }

        double total = 0;
        int count = 0;

        for (int i = 0; i < students.size(); i++) {

            Student student = students.get(i);

            // Include only students with recorded marks
            if (student.getGrades().size() > 0) {

                total = total + calculateGPA(student);
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }

        return total / count;
    }

    // 6. Calculate class median GPA
    public double calculateClassMedian() {

        ArrayList<Double> gpaList = new ArrayList<Double>();

        for (int i = 0; i < students.size(); i++) {

            Student student = students.get(i);

            if (student.getGrades().size() > 0) {

                gpaList.add(calculateGPA(student));
            }
        }

        if (gpaList.size() == 0) {
            return 0.0;
        }

        // Sort GPA values
        Collections.sort(gpaList);

        int size = gpaList.size();

        // Odd number of students
        if (size % 2 == 1) {

            return gpaList.get(size / 2);
        }

        // Even number of students
        else {

            double middle1 = gpaList.get(size / 2 - 1);
            double middle2 = gpaList.get(size / 2);

            return (middle1 + middle2) / 2;
        }
    }

    // 7. Display all students
    public void displayAllStudents() {

        if (students.size() == 0) {

            System.out.println("No students registered!");
            return;
        }

        System.out.println("-----------------------------------------------");
        System.out.println("ID       NAME                 GPA");
        System.out.println("-----------------------------------------------");

        for (int i = 0; i < students.size(); i++) {

            Student student = students.get(i);

            System.out.printf("%-8d %-20s %.2f%n",
                    student.getId(),
                    student.getName(),
                    calculateGPA(student));
        }

        System.out.println("-----------------------------------------------");
    }

    // 8. Generate student report card
    public void generateReportCard(int id) {

        Student student = findStudent(id);

        if (student == null) {

            System.out.println("Student not found!");
            return;
        }

        System.out.println("\n========== STUDENT REPORT CARD ==========");

        System.out.println("Student ID   : " + student.getId());
        System.out.println("Student Name : " + student.getName());

        System.out.println("-----------------------------------------");
        System.out.println("Subject                  Marks");
        System.out.println("-----------------------------------------");

        HashMap<String, Double> grades = student.getGrades();

        // Store subject names in an ArrayList
        ArrayList<String> subjects = new ArrayList<String>();

        for (String subject : grades.keySet()) {

            subjects.add(subject);
        }

        // Arrange subjects alphabetically
        Collections.sort(subjects);

        // Display subjects in sorted order
        for (int i = 0; i < subjects.size(); i++) {

            String subject = subjects.get(i);

            System.out.printf("%-24s %.2f%n",
                    subject, grades.get(subject));
        }

        System.out.println("-----------------------------------------");

        // Calculate average marks
        double total = 0;

        for (String subject : grades.keySet()) {

            total = total + grades.get(subject);
        }

        double average = 0;

        if (grades.size() > 0) {
            average = total / grades.size();
        }

        System.out.printf("Average Marks: %.2f%n", average);

        System.out.printf("GPA: %.2f / 10.00%n",
                calculateGPA(student));

        System.out.println("=========================================");
    }
}
