import transaction.Account;
import reports.TransactionReport;

public class BankApp {
    public static void main(String[] args) {
        Account account = new Account("ACC1001", 5000);
        TransactionReport report = new TransactionReport();

        boolean ok = account.deposit(2000);
        report.generate(account, "Deposit", 2000, ok);

        ok = account.withdraw(3000);
        report.generate(account, "Withdraw", 3000, ok);

        ok = account.withdraw(10000);
        report.generate(account, "Withdraw", 10000, ok);
    }
}
