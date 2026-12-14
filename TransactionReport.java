package reports;

import transaction.Account;

public class TransactionReport {
    public void generate(Account account, String type, double amount, boolean success) {
        System.out.println("Account: " + account.getAccountNumber()
                + " | " + type + ": Rs. " + amount
                + " | " + (success ? "SUCCESS" : "FAILED")
                + " | Balance: Rs. " + account.getBalance());
    }
}
