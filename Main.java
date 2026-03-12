package DSA;
import java.util.*;

class Student {

    int roll;
    String name;
    int marks;

    Student(int roll, String name, int marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println(roll + "\t" + name + "\t" + marks);
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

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