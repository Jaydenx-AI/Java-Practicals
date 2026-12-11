
package banking;

public class BankAccount {

    // Private attributes (Encapsulation)
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    // Default constructor
    public BankAccount() {
        this("Not assigned", "Not assigned", "Savings", 0.0);
    }

    // Parameterised constructor
    public BankAccount(String accountNumber, String accountHolder,
                       String accountType, double balance) {

        setAccountNumber(accountNumber);
        setAccountHolder(accountHolder);
        setAccountType(accountType);
        setBalance(balance);
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    // Setters with validation
    public void setAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Account number cannot be empty."
            );
        }
        this.accountNumber = accountNumber;
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Account holder cannot be empty."
            );
        }
        this.accountHolder = accountHolder;
    }

    public void setAccountType(String accountType) {
        if (accountType == null ||
            !(accountType.equalsIgnoreCase("Savings") ||
              accountType.equalsIgnoreCase("Current"))) {

            throw new IllegalArgumentException(
                "Account type must be Savings or Current."
            );
        }

        this.accountType = accountType.substring(0, 1).toUpperCase()
                + accountType.substring(1).toLowerCase();
    }

    public void setBalance(double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException(
                "Initial balance cannot be negative."
            );
        }
        this.balance = balance;
    }

    // Deposit method
    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit. Amount must be positive.");
            return false;
        }

        balance += amount;
        System.out.println("Deposit successful: KSh " + amount);
        return true;
    }

    // Withdraw method
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal. Amount must be positive.");
            return false;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return false;
        }

        balance -= amount;
        System.out.println("Withdrawal successful: KSh " + amount);
        return true;
    }

    // Display account details
    public void displayAccountDetails() {
        System.out.println("\n----- ACCOUNT DETAILS -----");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + accountType);
        System.out.printf("Balance: KSh %.2f%n", balance);
        System.out.println("---------------------------");
    }
}
