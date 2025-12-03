import java.io.*;
import java.util.*;

public class BankManagement {
    private List<Account> accountsList = new ArrayList<>();
    private final String FILE_NAME = "accounts.txt";

    // Load accounts from file
    public void loadAccounts() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            accountsList = (ArrayList<Account>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("No existing account data found. Starting fresh.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Save accounts to file
    public void saveAccounts() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(accountsList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Create account
    public void createAccount(int accountNumber, String name, double balance) {
        accountsList.add(new Account(accountNumber, name, balance));
        System.out.println("Account created successfully!");
        saveAccounts();
    }

    // Find account by account number
    public Account findAccount(int accountNumber) {
        for (Account acc : accountsList) {
            if (acc.getAccountNumber() == accountNumber)
                return acc;
        }
        return null;
    }

    // Deposit money
    public void deposit(int accountNumber, double amount) {
        try {
            Account acc = findAccount(accountNumber);
            if (acc != null) {
                acc.deposit(amount);
                System.out.println("Deposit successful.");
                saveAccounts();
            } else {
                System.out.println("Account not found.");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // Withdraw money
    public void withdraw(int accountNumber, double amount) {
        try {
            Account acc = findAccount(accountNumber);
            if (acc != null) {
                acc.withdraw(amount);
                System.out.println("Withdrawal successful.");
                saveAccounts();
            } else {
                System.out.println("Account not found.");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // Transfer money
    public void transfer(int fromAcc, int toAcc, double amount) {
        try {
            Account sender = findAccount(fromAcc);
            Account receiver = findAccount(toAcc);
            if (sender != null && receiver != null) {
                sender.withdraw(amount);
                receiver.deposit(amount);
                System.out.println("Transfer successful.");
                saveAccounts();
            } else {
                System.out.println("Sender or receiver account not found.");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // Balance inquiry
    public void balanceInquiry(int accountNumber) {
        Account acc = findAccount(accountNumber);
        if (acc != null) {
            acc.display();
        } else {
            System.out.println("Account not found.");
        }
    }

    // Delete account
    public void deleteAccount(int accountNumber) {
        Account acc = findAccount(accountNumber);
        if (acc != null) {
            accountsList.remove(acc);
            System.out.println("Account deleted successfully.");
            saveAccounts();
        } else {
            System.out.println("Account not found.");
        }
    }

    // Display all accounts
    public void displayAllAccounts() {
        for (Account acc : accountsList) {
            acc.display();
            System.out.println("--------------------");
        }
    }
}
