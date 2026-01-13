package studentsReccords;

import java.util.*;
import java.util.regex.*;

class Student {
    int roll;
    String name;

    Student(int r, String n) {
        roll = r;
        name = n;
    }
}

public class StudentManager implements StudentOps {

    List<Student> students = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public void addStudent() {
        try {
            System.out.print("Enter Roll No: ");
            int roll = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            if (!Pattern.matches("[A-Za-z ]+", name)) {
                System.out.println("Invalid Name");
                return;
            }

            students.add(new Student(roll, name));
            System.out.println("Student Added");
        } catch (Exception e) {
            System.out.println("Invalid Input");
            sc.nextLine();
        }
    }

    public void displayStudents() {
        for (Student s : students)
            System.out.println(s.roll + " " + s.name);
    }

    public void searchStudent() {
        System.out.print("Enter Roll No to Search: ");
        int r = sc.nextInt();

        for (Student s : students)
            if (s.roll == r) {
                System.out.println("Found: " + s.name);
                return;
            }
        System.out.println("Student Not Found");
    }

    public void removeStudent() {
        System.out.print("Enter Roll No to Remove: ");
        int r = sc.nextInt();

        students.removeIf(s -> s.roll == r);
        System.out.println("Removed if existed");
    }

    public static void main(String[] args) {
        StudentManager sm = new StudentManager();
        Scanner sc = new Scanner(System.in);
        int ch;

        do {
            System.out.println("\n1.Add 2.Display 3.Search 4.Remove 5.Exit");
            ch = sc.nextInt();

            switch (ch) {
                case 1: sm.addStudent(); break;
                case 2: sm.displayStudents(); break;
                case 3: sm.searchStudent(); break;
                case 4: sm.removeStudent(); break;
            }
        } while (ch != 5);
    }
}
