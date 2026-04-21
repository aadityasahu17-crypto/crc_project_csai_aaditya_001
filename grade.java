import java.util.Scanner;

class Student {
    String name;
    int rollNo;
    int[] marks;
    int total = 0;
    double average;
    double gpa;
    char grade;

    // Constructor
    Student(String name, int rollNo, int subjects) {
        this.name = name;
        this.rollNo = rollNo;
        marks = new int[subjects];
    }

    // Input marks
    void inputMarks() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks:");
        for (int i = 0; i < marks.length; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }
    }

    // Calculate result
    void calculateResult() {
        for (int i = 0; i < marks.length; i++) {
            total += marks[i];
        }

        average = total / (double) marks.length;

        if (average >= 90) {
            grade = 'A';
            gpa = 4.0;
        } else if (average >= 75) {
            grade = 'B';
            gpa = 3.0;
        } else if (average >= 60) {
            grade = 'C';
            gpa = 2.0;
        } else if (average >= 50) {
            grade = 'D';
            gpa = 1.0;
        } else {
            grade = 'F';
            gpa = 0.0;
        }
    }

    // Display result
    void display() {
        System.out.println("\n--- Student Details ---");
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
        System.out.println("GPA: " + gpa);
    }
}

// Main class
public class StudentGradeSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        Student s = new Student(name, roll, n);

        s.inputMarks();
        s.calculateResult();
        s.display();
    }
}