import java.util.Scanner;

enum Result { PASS, FAIL, ABSENT }

class Student {
    String usn;
    String name;
    Integer marks; // wrapper object
    Result status;

    Student(String usn, String name, int marks) {
        this.usn = usn;
        this.name = name;
        this.marks = marks; // autoboxing: int -> Integer
        evaluate();
    }

    void evaluate() {
        int m = marks; // unboxing: Integer -> int
        if (m == -1) status = Result.ABSENT;
        else if (m >= 40) status = Result.PASS;
        else status = Result.FAIL;
    }

    void display() {
        System.out.println(usn + " | " + name + " | Marks: " + marks + " | " + status);
    }
}

public class ExamDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of students: ");
        int n = Integer.parseInt(sc.nextLine().trim());
        Student[] list = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.print("USN: ");
            String usn = sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            int marks;
            do {
                System.out.print("Marks (0-100, -1 if absent): ");
                marks = Integer.parseInt(sc.nextLine().trim());
            } while (marks < -1 || marks > 100);
            list[i] = new Student(usn, name, marks);
        }

        System.out.println("\n--- Results ---");
        Integer total = 0;
        int appeared = 0;
        for (Student s : list) {
            s.display();
            if (s.status != Result.ABSENT) {
                total += s.marks; // unbox, add, box again
                appeared++;
            }
        }
        if (appeared > 0) {
            System.out.printf("Average of students who appeared: %.2f%n",
                    total.doubleValue() / appeared);
        }
    }
}
