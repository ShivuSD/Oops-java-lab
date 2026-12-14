import java.util.LinkedList;
import java.util.Scanner;

public class BusRouteDemo {
    static Scanner sc = new Scanner(System.in);
    static LinkedList<String> route = new LinkedList<>();

    static String ask(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    static int askInt(String prompt) {
        try {
            return Integer.parseInt(ask(prompt));
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static int find(String stop) {
        for (int i = 0; i < route.size(); i++) {
            if (route.get(i).equalsIgnoreCase(stop)) return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1.Add first 2.Add last 3.Add at position "
                    + "4.Remove by name 5.Remove by position 6.Search 7.Display 8.Exit");
            int choice = askInt("Choice: ");

            switch (choice) {
                case 1 -> {
                    route.addFirst(ask("Stop name: "));
                    System.out.println("Stop added.");
                }
                case 2 -> {
                    route.addLast(ask("Stop name: "));
                    System.out.println("Stop added.");
                }
                case 3 -> {
                    int pos = askInt("Position (1 to " + (route.size() + 1) + "): ");
                    if (pos < 1 || pos > route.size() + 1) {
                        System.out.println("Invalid position.");
                    } else {
                        route.add(pos - 1, ask("Stop name: "));
                        System.out.println("Stop added.");
                    }
                }
                case 4 -> {
                    int i = find(ask("Stop name: "));
                    if (i == -1) System.out.println("Stop not found.");
                    else System.out.println("Removed " + route.remove(i));
                }
                case 5 -> {
                    int pos = askInt("Position: ");
                    if (pos < 1 || pos > route.size()) System.out.println("Stop not found.");
                    else System.out.println("Removed " + route.remove(pos - 1));
                }
                case 6 -> {
                    int i = find(ask("Stop name: "));
                    System.out.println(i == -1 ? "Stop not found." : "Found at position " + (i + 1));
                }
                case 7 -> System.out.println(route.isEmpty()
                        ? "Route is empty." : String.join(" -> ", route));
                case 8 -> {
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
