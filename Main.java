//Package in Java topic//
package DSA;
// Topic: Java Library Import //
import java.util.*;

//Topic: Class and Object (Object-Oriented Programming) //
class Student {

// Topic: Variables / Attributes //
    int roll;
    String name;
    int marks;

// Topic: Constructor //   
    Student(int roll, String name, int marks) {

        // Topic: this Keyword //
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }
// Topic: Method / Function //
    void display() {
        // Topic: Output in Java //
        System.out.println(roll + "\t" + name + "\t" + marks);
    }
}
// Topic: Main Class //
public class Main {
// Object Creation (Scanner) //
    static Scanner sc = new Scanner(System.in);
    /// Topic : ArrayList //
    static ArrayList<Student> students = new ArrayList<>();
// Topic: Static Methods //
    static void addStudent() {

        System.out.print("Enter Roll: ");
        int roll = sc.nextInt();

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        students.add(new Student(roll, name, marks));

        System.out.println("Student Added Successfully!");
    }

    static void displayStudents() {
// 16. Conditional Statement //
        if (students.isEmpty()) {
            System.out.println("No student records.");
            return;
        }

        System.out.println("\nRoll\tName\tMarks");

        for (Student s : students) {
            s.display();
        }
    }

    static void deleteStudent() {

        if (students.isEmpty()) {
            System.out.println("No student to delete.");
            return;
        }

        students.remove(students.size() - 1);

        System.out.println("Last student deleted.");
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n1 Add Student");
            System.out.println("2 Display Students");
            System.out.println("3 Delete Student");
            System.out.println("4 Exit");

            System.out.print("Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
// Case Statements //
                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    deleteStudent();
                    break;

                case 4:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

}
