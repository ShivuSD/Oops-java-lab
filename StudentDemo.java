import java.util.Scanner;

class Student {
    String usn;
    String name;

    void accept(Scanner sc) {
        System.out.print("Enter USN: ");
        usn = sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
    }

    void display() {
        System.out.println("USN: " + usn + ", Name: " + name);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of students: ");
        int n = Integer.parseInt(sc.nextLine().trim());

        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            students[i] = new Student();
            students[i].accept(sc);
        }

        System.out.println("\n--- Student Details ---");
        for (Student s : students) {
            s.display();
        }
    }
}
