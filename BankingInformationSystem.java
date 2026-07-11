import java.io.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Banking Information System
 * A comprehensive banking application that manages customer accounts, transactions, and operations
 */

class BankAccount {
    private String accountNumber;
    private String customerName;
    private double balance;
    private String accountType; // Savings, Checking, Business
    private LocalDateTime createdDate;
    private List<Transaction> transactionHistory;

    public BankAccount(String accountNumber, String customerName, String accountType, double initialBalance) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.accountType = accountType;
        this.balance = initialBalance;
        this.createdDate = LocalDateTime.now();
        this.transactionHistory = new ArrayList<>();
    }

    // Getter methods
    public String getAccountNumber() { return accountNumber; }
    public String getCustomerName() { return customerName; }
    public double getBalance() { return balance; }
    public String getAccountType() { return accountType; }
    public LocalDateTime getCreatedDate() { return createdDate; }
    public List<Transaction> getTransactionHistory() { return transactionHistory; }

    // Setter methods
    public void setBalance(double balance) { this.balance = balance; }

    // Add transaction to history
    public void addTransaction(Transaction transaction) {
        transactionHistory.add(transaction);
    }

    // Display account details
    public void displayAccountDetails() {
        System.out.println("\n========== ACCOUNT DETAILS ==========");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Account Type: " + accountType);
        System.out.println("Current Balance: ₹" + String.format("%.2f", balance));
        System.out.println("Account Created: " + createdDate);
        System.out.println("=====================================");
    }
}

class Transaction {
    private String transactionId;
    private String type; // Deposit, Withdrawal, Transfer
    private double amount;
    private LocalDateTime timestamp;
    private String description;

    public Transaction(String type, double amount, String description) {
        this.transactionId = "TXN" + System.currentTimeMillis();
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
        this.description = description;
    }

    // Getter methods
    public String getTransactionId() { return transactionId; }
    public String getType() { return type; }
    public double getAmount() { return amount; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getDescription() { return description; }

    // Display transaction details
    public void displayTransaction() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        System.out.printf("ID: %s | Type: %s | Amount: ₹%.2f | Time: %s | Description: %s\n",
                transactionId, type, amount, timestamp.format(formatter), description);
    }
}

class BankingSystem {
    private Map<String, BankAccount> accounts;
    private int nextAccountNumber;

    public BankingSystem() {
        this.accounts = new HashMap<>();
        this.nextAccountNumber = 1001;
    }

    // Create a new account
    public void createAccount(String customerName, String accountType, double initialBalance) {
        String accountNumber = "ACC" + nextAccountNumber++;
        BankAccount account = new BankAccount(accountNumber, customerName, accountType, initialBalance);
        accounts.put(accountNumber, account);
        System.out.println("✓ Account created successfully!");
        System.out.println("Account Number: " + accountNumber);
        account.displayAccountDetails();
    }

    // Deposit money into an account
    public void deposit(String accountNumber, double amount) {
        if (accounts.containsKey(accountNumber)) {
            if (amount > 0) {
                BankAccount account = accounts.get(accountNumber);
                account.setBalance(account.getBalance() + amount);
                Transaction transaction = new Transaction("Deposit", amount, "Cash deposit");
                account.addTransaction(transaction);
                System.out.println("✓ Deposit successful!");
                System.out.println("Amount: ₹" + amount);
                System.out.println("New Balance: ₹" + String.format("%.2f", account.getBalance()));
            } else {
                System.out.println("✗ Error: Deposit amount must be positive!");
            }
        } else {
            System.out.println("✗ Error: Account not found!");
        }
    }

    // Withdraw money from an account
    public void withdraw(String accountNumber, double amount) {
        if (accounts.containsKey(accountNumber)) {
            BankAccount account = accounts.get(accountNumber);
            if (amount > 0 && amount <= account.getBalance()) {
                account.setBalance(account.getBalance() - amount);
                Transaction transaction = new Transaction("Withdrawal", amount, "Cash withdrawal");
                account.addTransaction(transaction);
                System.out.println("✓ Withdrawal successful!");
                System.out.println("Amount: ₹" + amount);
                System.out.println("Remaining Balance: ₹" + String.format("%.2f", account.getBalance()));
            } else if (amount <= 0) {
                System.out.println("✗ Error: Withdrawal amount must be positive!");
            } else {
                System.out.println("✗ Error: Insufficient balance!");
            }
        } else {
            System.out.println("✗ Error: Account not found!");
        }
    }

    // Transfer money between accounts
    public void transfer(String fromAccount, String toAccount, double amount) {
        if (accounts.containsKey(fromAccount) && accounts.containsKey(toAccount)) {
            BankAccount from = accounts.get(fromAccount);
            BankAccount to = accounts.get(toAccount);

            if (amount > 0 && amount <= from.getBalance()) {
                from.setBalance(from.getBalance() - amount);
                to.setBalance(to.getBalance() + amount);

                Transaction txnFrom = new Transaction("Transfer", amount, "Transfer to " + to.getCustomerName());
                Transaction txnTo = new Transaction("Deposit", amount, "Transfer from " + from.getCustomerName());

                from.addTransaction(txnFrom);
                to.addTransaction(txnTo);

                System.out.println("✓ Transfer successful!");
                System.out.println("From: " + from.getCustomerName() + " | To: " + to.getCustomerName());
                System.out.println("Amount: ₹" + amount);
            } else if (amount <= 0) {
                System.out.println("✗ Error: Transfer amount must be positive!");
            } else {
                System.out.println("✗ Error: Insufficient balance in source account!");
            }
        } else {
            System.out.println("✗ Error: One or both accounts not found!");
        }
    }

    // Check account balance
    public void checkBalance(String accountNumber) {
        if (accounts.containsKey(accountNumber)) {
            BankAccount account = accounts.get(accountNumber);
            System.out.println("\n========== BALANCE INQUIRY ==========");
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Customer Name: " + account.getCustomerName());
            System.out.println("Current Balance: ₹" + String.format("%.2f", account.getBalance()));
            System.out.println("=====================================");
        } else {
            System.out.println("✗ Error: Account not found!");
        }
    }

    // View transaction history
    public void viewTransactionHistory(String accountNumber) {
        if (accounts.containsKey(accountNumber)) {
            BankAccount account = accounts.get(accountNumber);
            System.out.println("\n========== TRANSACTION HISTORY ==========");
            System.out.println("Account: " + account.getCustomerName() + " (" + accountNumber + ")");
            System.out.println("=========================================");

            List<Transaction> history = account.getTransactionHistory();
            if (history.isEmpty()) {
                System.out.println("No transactions yet.");
            } else {
                for (Transaction txn : history) {
                    txn.displayTransaction();
                }
            }
            System.out.println("=========================================");
        } else {
            System.out.println("✗ Error: Account not found!");
        }
    }

    // Display all accounts
    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts in the system.");
            return;
        }

        System.out.println("\n========== ALL ACCOUNTS ==========");
        for (BankAccount account : accounts.values()) {
            System.out.printf("%-15s | %-20s | %-12s | ₹%-10.2f\n",
                    account.getAccountNumber(),
                    account.getCustomerName(),
                    account.getAccountType(),
                    account.getBalance());
        }
        System.out.println("===================================");
    }

    // Delete an account
    public void deleteAccount(String accountNumber) {
        if (accounts.containsKey(accountNumber)) {
            BankAccount account = accounts.get(accountNumber);
            if (account.getBalance() == 0) {
                accounts.remove(accountNumber);
                System.out.println("✓ Account deleted successfully!");
            } else {
                System.out.println("✗ Error: Cannot delete account with non-zero balance!");
            }
        } else {
            System.out.println("✗ Error: Account not found!");
        }
    }

    // Calculate total bank assets
    public void calculateTotalAssets() {
        double totalAssets = 0;
        for (BankAccount account : accounts.values()) {
            totalAssets += account.getBalance();
        }
        System.out.println("\n========== BANK ASSETS ==========");
        System.out.println("Total Assets: ₹" + String.format("%.2f", totalAssets));
        System.out.println("Total Accounts: " + accounts.size());
        System.out.println("==================================");
    }
}

public class BankingInformationSystem {
    static BankingSystem bank = new BankingSystem();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║  Welcome to Banking Information System  ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getValidInput();

            switch (choice) {
                case 1:
                    createNewAccount();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    transferMoney();
                    break;
                case 5:
                    checkBalance();
                    break;
                case 6:
                    viewHistory();
                    break;
                case 7:
                    bank.displayAllAccounts();
                    break;
                case 8:
                    bank.calculateTotalAssets();
                    break;
                case 9:
                    deleteAccount();
                    break;
                case 10:
                    System.out.println("Thank you for using Banking Information System!");
                    running = false;
                    break;
                default:
                    System.out.println("✗ Invalid option! Please try again.\n");
            }
        }
        scanner.close();
    }

    static void displayMenu() {
        System.out.println("╔════════════════ MAIN MENU ════════════════╗");
        System.out.println("║ 1. Create New Account                      ║");
        System.out.println("║ 2. Deposit Money                           ║");
        System.out.println("║ 3. Withdraw Money                          ║");
        System.out.println("║ 4. Transfer Money                          ║");
        System.out.println("║ 5. Check Balance                           ║");
        System.out.println("║ 6. View Transaction History                ║");
        System.out.println("║ 7. Display All Accounts                    ║");
        System.out.println("║ 8. Calculate Total Bank Assets             ║");
        System.out.println("║ 9. Delete Account                          ║");
        System.out.println("║ 10. Exit                                   ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.print("Enter your choice (1-10): ");
    }

    static int getValidInput() {
        try {
            int choice = scanner.nextInt();
            scanner.nextLine();
            return choice;
        } catch (InputMismatchException e) {
            scanner.nextLine();
            return -1;
        }
    }

    static void createNewAccount() {
        System.out.println("\n========== CREATE NEW ACCOUNT ==========");
        System.out.print("Enter customer name: ");
        String name = scanner.nextLine();

        System.out.println("Account Types: 1. Savings 2. Checking 3. Business");
        System.out.print("Select account type: ");
        int type = getValidInput();
        String accountType = "";

        switch (type) {
            case 1: accountType = "Savings"; break;
            case 2: accountType = "Checking"; break;
            case 3: accountType = "Business"; break;
            default:
                System.out.println("✗ Invalid account type!");
                return;
        }

        System.out.print("Enter initial balance: ");
        double balance = scanner.nextDouble();
        scanner.nextLine();

        if (balance < 0) {
            System.out.println("✗ Balance cannot be negative!");
            return;
        }

        bank.createAccount(name, accountType, balance);
    }

    static void depositMoney() {
        System.out.println("\n========== DEPOSIT MONEY ==========");
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();

        System.out.print("Enter deposit amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        bank.deposit(accountNumber, amount);
    }

    static void withdrawMoney() {
        System.out.println("\n========== WITHDRAW MONEY ==========");
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();

        System.out.print("Enter withdrawal amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        bank.withdraw(accountNumber, amount);
    }

    static void transferMoney() {
        System.out.println("\n========== TRANSFER MONEY ==========");
        System.out.print("Enter source account number: ");
        String fromAccount = scanner.nextLine();

        System.out.print("Enter destination account number: ");
        String toAccount = scanner.nextLine();

        System.out.print("Enter transfer amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        bank.transfer(fromAccount, toAccount, amount);
    }

    static void checkBalance() {
        System.out.println("\n========== CHECK BALANCE ==========");
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();

        bank.checkBalance(accountNumber);
    }

    static void viewHistory() {
        System.out.println("\n========== VIEW TRANSACTION HISTORY ==========");
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();

        bank.viewTransactionHistory(accountNumber);
    }

    static void deleteAccount() {
        System.out.println("\n========== DELETE ACCOUNT ==========");
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();

        bank.deleteAccount(accountNumber);
    }
}
