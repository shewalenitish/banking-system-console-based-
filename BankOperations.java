public interface BankOperations {
    void createAccount(String name, double initialDeposit);

    void deposit(String accNo, double amount);

    void withdraw(String accNo, double amount);

    void transfer(String fromAcc, String toAcc, double amount);

    void checkBalance(String accNo);
}
