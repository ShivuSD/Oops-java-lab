import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

class Student {
    String usn, name, branch;
    double cgpa;

    Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    @Override
    public String toString() {
        return usn + " | " + name + " | " + branch + " | CGPA: " + cgpa;
    }
}

public class PlacementDemo {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> list = new ArrayList<>();
    static HashMap<String, Student> map = new HashMap<>();

    static String ask(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    static void register() {
        String usn = ask("USN: ").toUpperCase();
        if (map.containsKey(usn)) {
            System.out.println("USN already registered.");
            return;
        }
        String name = ask("Name: ");
        String branch = ask("Branch: ");
        try {
            double cgpa = Double.parseDouble(ask("CGPA: "));
            if (cgpa < 0 || cgpa > 10) {
                System.out.println("CGPA must be between 0 and 10.");
                return;
            }
            Student s = new Student(usn, name, branch, cgpa);
            list.add(s);
            map.put(usn, s);
            System.out.println("Registered.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid CGPA.");
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1.Register 2.Search 3.Remove 4.Display all 5.Exit");
            switch (ask("Choice: ")) {
                case "1" -> register();
                case "2" -> {
                    Student s = map.get(ask("USN: ").toUpperCase());
                    System.out.println(s == null ? "Not found." : s.toString());
                }
                case "3" -> {
                    Student s = map.remove(ask("USN: ").toUpperCase());
                    if (s == null) {
                        System.out.println("Not found.");
                    } else {
                        list.remove(s);
                        System.out.println("Removed.");
                    }
                }
                case "4" -> {
                    if (list.isEmpty()) System.out.println("No students registered.");
                    Iterator<Student> it = list.iterator();
                    while (it.hasNext()) System.out.println(it.next());
                }
                case "5" -> {
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
