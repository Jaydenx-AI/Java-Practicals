
package banking;

public class Main {

    public static void main(String[] args) {

        // Account 1: Using the default constructor
        BankAccount account1 = new BankAccount();

        // Using setters to assign account information
        account1.setAccountNumber("ACC001");
        account1.setAccountHolder("Jayden Ngoya");
        account1.setAccountType("Savings");
        account1.setBalance(10000);

        // Account 2: Using the parameterised constructor
        BankAccount account2 = new BankAccount(
            "ACC002",
            "John Kamau",
            "Current",
            20000
        );

        // Display account information using getters
        System.out.println("ACCOUNT 1 INFORMATION");
        System.out.println("Holder: " + account1.getAccountHolder());
        System.out.println("Account Number: " + account1.getAccountNumber());
        System.out.println("Balance: KSh " + account1.getBalance());

        System.out.println("\nACCOUNT 2 INFORMATION");
        System.out.println("Holder: " + account2.getAccountHolder());
        System.out.println("Account Number: " + account2.getAccountNumber());
        System.out.println("Balance: KSh " + account2.getBalance());

        // Deposit transactions
        System.out.println("\n--- DEPOSIT TRANSACTIONS ---");
        account1.deposit(5000);
        account2.deposit(3000);

        // Withdrawal transactions
        System.out.println("\n--- WITHDRAWAL TRANSACTIONS ---");
        account1.withdraw(2000);
        account2.withdraw(5000);

        // Handling invalid transactions
        System.out.println("\n--- INVALID TRANSACTIONS ---");
        account1.deposit(-500);
        account2.withdraw(50000);

        // Display final account details
        System.out.println("\n--- FINAL ACCOUNT DETAILS ---");
        account1.displayAccountDetails();
        account2.displayAccountDetails();
    }
}
