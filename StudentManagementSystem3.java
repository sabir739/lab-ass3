import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// ===================== Custom Exception ==========================
class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String message) {
        super(message);
    }
}

// ===================== Loader Thread (Runnable) ==================
class Loader implements Runnable {
    @Override
    public void run() {
        System.out.print("Loading");
        try {
            for (int i = 0; i < 5; i++) {
                Thread.sleep(400); // simulate delay
                System.out.print(".");
            }
        } catch (InterruptedException e) {
            System.out.println("\nLoading interrupted.");
        }
        System.out.println(); // new line after loading
    }
}

// ===================== Abstract Person Class =====================
abstract class Person {
    protected String name;
    protected String email;

    public Person() {}

    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public abstract void displayInfo();
}

// ===================== Student Class =============================
class Student extends Person {
    private Integer rollNo;   // Wrapper for autoboxing
    private String course;
    private Double marks;     // Wrapper for autoboxing
    private char grade;

    public Student(Integer rollNo, String name, String email, String course, Double marks) {
        super(name, email);
        this.rollNo = rollNo;
        this.course = course;
        this.marks = marks;
        calculateGrade();
    }

    public Integer getRollNo() {
        return rollNo;
    }

    public Double getMarks() {
        return marks;
    }

    public void setMarks(Double marks) {
        this.marks = marks;
        calculateGrade();
    }

    public void calculateGrade() {
        double m = (marks == null) ? 0.0 : marks;
        if (m >= 90) grade = 'A';
        else if (m >= 80) grade = 'B';
        else if (m >= 70) grade = 'C';
        else grade = 'D';
    }

    @Override
    public void displayInfo() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
    }
}

// ===================== RecordActions Interface ===================
interface RecordActions {
    void addStudent(Student s);
    void deleteStudent(int rollNo) throws StudentNotFoundException;
    void updateStudentMarks(int rollNo, double newMarks) throws StudentNotFoundException;
    Student searchStudent(int rollNo) throws StudentNotFoundException;
    void viewAllStudents();
}

// ===================== StudentManager Class ======================
class StudentManager implements RecordActions {

    // Map for efficient management, key = rollNo
    private Map<Integer, Student> studentMap = new HashMap<>();

    @Override
    public void addStudent(Student s) {
        Integer key = s.getRollNo(); // autoboxing
        if (studentMap.containsKey(key)) {
            System.out.println("Error: Duplicate Roll Number. Student not added.");
        } else {
            studentMap.put(key, s);
        }
    }

    @Override
    public void deleteStudent(int rollNo) throws StudentNotFoundException {
        Integer key = Integer.valueOf(rollNo);
        if (studentMap.remove(key) == null) {
            throw new StudentNotFoundException("Student with roll no " + rollNo + " not found for deletion.");
        }
    }

    @Override
    public void updateStudentMarks(int rollNo, double newMarks) throws StudentNotFoundException {
        Integer key = Integer.valueOf(rollNo);
        Student s = studentMap.get(key);
        if (s == null) {
            throw new StudentNotFoundException("Student with roll no " + rollNo + " not found for update.");
        }
        s.setMarks(Double.valueOf(newMarks)); // wrapper Double
    }

    @Override
    public Student searchStudent(int rollNo) throws StudentNotFoundException {
        Integer key = Integer.valueOf(rollNo);
        Student s = studentMap.get(key);
        if (s == null) {
            throw new StudentNotFoundException("Student with roll no " + rollNo + " not found.");
        }
        return s;
    }

    @Override
    public void viewAllStudents() {
        if (studentMap.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        for (Student s : studentMap.values()) {
            s.displayInfo();
            System.out.println("--------------------------");
        }
    }
}

// ===================== Main Application ==========================
public class StudentManagementSystem3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        try {
            // ==== Input with Validation + Wrapper Classes ====
            System.out.print("Enter Roll No (Integer): ");
            Integer rollNo = null;
            while (rollNo == null) {
                try {
                    String rollInput = sc.nextLine();
                    if (rollInput.trim().isEmpty()) {
                        throw new IllegalArgumentException("Roll number cannot be empty.");
                    }
                    rollNo = Integer.valueOf(rollInput); // Wrapper + autoboxing
                } catch (NumberFormatException e) {
                    System.out.print("Invalid number. Enter Roll No (Integer) again: ");
                } catch (IllegalArgumentException e) {
                    System.out.print(e.getMessage() + " Enter Roll No (Integer) again: ");
                }
            }

            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            if (name.trim().isEmpty()) {
                throw new IllegalArgumentException("Name cannot be empty.");
            }

            System.out.print("Enter Email: ");
            String email = sc.nextLine();
            if (email.trim().isEmpty()) {
                throw new IllegalArgumentException("Email cannot be empty.");
            }

            System.out.print("Enter Course: ");
            String course = sc.nextLine();
            if (course.trim().isEmpty()) {
                throw new IllegalArgumentException("Course cannot be empty.");
            }

            System.out.print("Enter Marks: ");
            Double marks = null;
            while (marks == null) {
                try {
                    String marksInput = sc.nextLine();
                    if (marksInput.trim().isEmpty()) {
                        throw new IllegalArgumentException("Marks cannot be empty.");
                    }
                    marks = Double.valueOf(marksInput); // Wrapper Double + autoboxing
                    if (marks < 0 || marks > 100) {
                        throw new IllegalArgumentException("Marks must be between 0 and 100.");
                    }
                } catch (NumberFormatException e) {
                    System.out.print("Invalid marks. Enter numeric value again: ");
                } catch (IllegalArgumentException e) {
                    System.out.print(e.getMessage() + " Enter Marks again: ");
                }
            }

            // ==== Multithreading: show loading while adding student ====
            Loader loader = new Loader();
            Thread loadingThread = new Thread(loader);
            loadingThread.start();
            try {
                loadingThread.join(); // wait for loading to finish
            } catch (InterruptedException e) {
                System.out.println("Main thread interrupted during loading.");
            }

            // ==== Create and Add Student ====
            Student s = new Student(rollNo, name, email, course, marks);
            manager.addStudent(s);

            // ==== Display the Added Student ====
            s.displayInfo();

            // (Optional) Example of searching with custom exception handling
            /*
            try {
                Student found = manager.searchStudent(rollNo);
                System.out.println("Searched Student:");
                found.displayInfo();
            } catch (StudentNotFoundException e) {
                System.out.println(e.getMessage());
            }
            */

        } catch (IllegalArgumentException e) {
            // Top-level validation error
            System.out.println("Input Error: " + e.getMessage());
        } catch (Exception e) {
            // Any other unexpected runtime error
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            // Finally block always executes
            System.out.println("Program execution completed.");
            sc.close();
        }
    }
}
