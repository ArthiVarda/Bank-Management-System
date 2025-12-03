import java.io.Serializable;

public class Account implements Serializable {
    private int accountNumber;
    private String name;
    private double balance;

    public Account(int accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    // Getters
    public int getAccountNumber() { return accountNumber; }
    public String getName() { return name; }
    public double getBalance() { return balance; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setBalance(double balance) { this.balance = balance; }

    // Deposit method
    public void deposit(double amount) throws Exception {
        if (amount <= 0) throw new Exception("Deposit amount must be positive.");
        balance += amount;
    }

    // Withdraw method
    public void withdraw(double amount) throws Exception {
        if (amount <= 0) throw new Exception("Withdrawal amount must be positive.");
        if (amount > balance) throw new Exception("Insufficient balance.");
        balance -= amount;
    }

    // Display account info
    public void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + name);
        System.out.println("Balance: $" + balance);
    }
}
