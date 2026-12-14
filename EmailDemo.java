import java.util.Scanner;

public class EmailDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter email address: ");
        String raw = sc.nextLine();
        String email = raw.trim();

        int at = email.indexOf('@');
        if (at <= 0 || at != email.lastIndexOf('@') || at == email.length() - 1) {
            System.out.println("Invalid email address.");
            return;
        }

        System.out.println("1. Length: " + email.length());
        System.out.println("2. Username: " + email.substring(0, at));

        String domain = email.substring(at + 1);
        System.out.println("3. Domain: " + domain);
        System.out.println("   Institution email: " + domain.equalsIgnoreCase("bmsce.ac.in"));

        String lower = email.toLowerCase();
        System.out.println("4. Lowercase: " + lower);

        System.out.print("Enter prefix to check: ");
        String prefix = sc.nextLine().trim();
        System.out.println("5. " + (email.startsWith(prefix)
                ? "Email starts with " + prefix
                : "Email does not start with " + prefix));

        System.out.println("6. Ends with bmsce.ac.in: " + lower.endsWith("@bmsce.ac.in"));

        System.out.println("7. Updated email: "
                + lower.replace("@bmsce.ac.in", "@cse.bmsce.ac.in"));

        System.out.print("Enter character/sequence to search: ");
        String seq = sc.nextLine();
        System.out.println("8. Contains '" + seq + "': " + email.contains(seq));

        System.out.println("9. Trimmed email: '" + email + "'");

        System.out.print("Enter second email to compare: ");
        String second = sc.nextLine().trim();
        System.out.println("10. " + (email.equalsIgnoreCase(second)
                ? "Emails are identical" : "Emails are different"));
    }
}
