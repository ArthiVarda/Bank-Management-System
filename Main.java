import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BankManagement bank = new BankManagement();
        bank.loadAccounts();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Bank Management System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Balance Inquiry");
            System.out.println("6. Delete Account");
            System.out.println("7. Display All Accounts");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Account Holder Name: ");
                    String name = sc.nextLine();
                    System.out.print("Initial Balance: ");
                    double balance = sc.nextDouble();
                    bank.createAccount(accNo, name, balance);
                }
                case 2 -> {
                    System.out.print("Account Number: ");
                    int accNo = sc.nextInt();
                    System.out.print("Amount to Deposit: ");
                    double amount = sc.nextDouble();
                    bank.deposit(accNo, amount);
                }
                case 3 -> {
                    System.out.print("Account Number: ");
                    int accNo = sc.nextInt();
                    System.out.print("Amount to Withdraw: ");
                    double amount = sc.nextDouble();
                    bank.withdraw(accNo, amount);
                }
                case 4 -> {
                    System.out.print("Sender Account Number: ");
                    int from = sc.nextInt();
                    System.out.print("Receiver Account Number: ");
                    int to = sc.nextInt();
                    System.out.print("Amount to Transfer: ");
                    double amount = sc.nextDouble();
                    bank.transfer(from, to, amount);
                }
                case 5 -> {
                    System.out.print("Account Number: ");
                    int accNo = sc.nextInt();
                    bank.balanceInquiry(accNo);
                }
                case 6 -> {
                    System.out.print("Account Number: ");
                    int accNo = sc.nextInt();
                    bank.deleteAccount(accNo);
                }
                case 7 -> bank.displayAllAccounts();
                case 0 -> {
                    System.out.println("Exiting system...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
