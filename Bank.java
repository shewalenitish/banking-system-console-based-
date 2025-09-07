import java.util.HashMap;

public class Bank {
    private HashMap<Integer, BankAccount> accounts = new HashMap<>();
    private int nextAccountNumber = 1001; // numeric account numbers start from 1001

    // Create Account
    public BankAccount createAccount(String name, double initialDeposit) {
        int accNo = nextAccountNumber++;
        BankAccount account = new BankAccount(accNo, name, initialDeposit);
        accounts.put(accNo, account);
        System.out.println("Account created successfully. Account Number: " + accNo);
        return account;
    }

    // Get account by number
    public BankAccount getAccount(int accNo) {
        return accounts.get(accNo);
    }

    // Display all accounts
    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        System.out.println("---- All Bank Accounts ----");
        for (BankAccount acc : accounts.values()) {
            System.out.println("Account No: " + acc.getAccountNumber() +
                    ", Name: " + acc.getCustomerName() +
                    ", Balance: ₹" + acc.getBalance());
        }
    }
}
