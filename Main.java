import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        BankAccount loggedInAccount = null;

        while (!exit) {
            if (loggedInAccount == null) {
                System.out.println("\n--- Mini Banking System ---");
                System.out.println("1. Create Account");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Choose an option: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter your name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter initial deposit: ₹");
                        double deposit = sc.nextDouble();
                        sc.nextLine();
                        loggedInAccount = bank.createAccount(name, deposit);
                        break;
                    case 2:
                        System.out.print("Enter account number to login: ");
                        int accNo = sc.nextInt();
                        sc.nextLine();
                        BankAccount account = bank.getAccount(accNo);
                        if (account != null) {
                            loggedInAccount = account;
                            System.out.println("Logged in successfully as " + loggedInAccount.getCustomerName());
                        } else {
                            System.out.println("Account not found!");
                        }
                        break;
                    case 3:
                        exit = true;
                        System.out.println("Thank you for using Mini Banking System!");
                        break;
                    default:
                        System.out.println("Invalid option!");
                }
            } else {
                // Logged-in menu
                System.out.println("\n--- Welcome " + loggedInAccount.getCustomerName() + " ---");
                System.out.println("1. Deposit Money");
                System.out.println("2. Withdraw Money");
                System.out.println("3. Transfer Money");
                System.out.println("4. Check Balance");
                System.out.println("5. Logout");
                System.out.print("Choose an option: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter deposit amount: ₹");
                        double depAmount = sc.nextDouble();
                        sc.nextLine();
                        loggedInAccount.deposit(depAmount);
                        break;
                    case 2:
                        System.out.print("Enter withdraw amount: ₹");
                        double withAmount = sc.nextDouble();
                        sc.nextLine();
                        loggedInAccount.withdraw(withAmount);
                        break;
                    case 3:
                        System.out.print("Enter account number to transfer to: ");
                        int toAccNo = sc.nextInt();
                        sc.nextLine();
                        BankAccount toAccount = bank.getAccount(toAccNo);
                        if (toAccount != null) {
                            System.out.print("Enter amount to transfer: ₹");
                            double transferAmount = sc.nextDouble();
                            sc.nextLine();
                            loggedInAccount.transfer(toAccount, transferAmount);
                        } else {
                            System.out.println("Account not found!");
                        }
                        break;
                    case 4:
                        System.out.println("Account Balance: ₹" + loggedInAccount.getBalance());
                        break;
                    case 5:
                        System.out.println("Logged out from account " + loggedInAccount.getCustomerName());
                        loggedInAccount = null;
                        break;
                    default:
                        System.out.println("Invalid option!");
                }
            }
        }

        sc.close();
    }
}
