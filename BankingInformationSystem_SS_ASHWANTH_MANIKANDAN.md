# Banking Information System - Project Report

**Student Name:** SS ASHWANTH MANIKANDAN  
**Date:** July 11, 2026

---

## 1. Project Overview

The **Banking Information System** is a comprehensive Java-based application designed to manage customer bank accounts and financial transactions. This system demonstrates core Object-Oriented Programming (OOP) concepts including encapsulation, inheritance, and polymorphism.

### Objective
To create a functional banking platform that allows:
- Account creation and management
- Deposit and withdrawal operations
- Inter-account money transfers
- Transaction history tracking
- Real-time balance inquiries
- Bank asset management

---

## 2. Key Features

### 2.1 Account Management
- **Create Accounts**: Support for multiple account types (Savings, Checking, Business)
- **Auto-generated Account Numbers**: Sequential account ID generation (ACC1001, ACC1002, etc.)
- **Account Information**: Stores customer name, balance, account type, and creation date
- **Delete Accounts**: Remove accounts with zero balance

### 2.2 Financial Operations
- **Deposit**: Add funds to any account with validation
- **Withdrawal**: Remove funds with insufficient balance checks
- **Transfer**: Move money between accounts securely
- **Balance Inquiry**: Real-time balance checking

### 2.3 Transaction Management
- **Transaction History**: Complete record of all operations per account
- **Transaction IDs**: Unique identifier for each transaction
- **Timestamps**: Precise recording of transaction date and time
- **Transaction Details**: Type, amount, and description for each operation

### 2.4 Administrative Features
- **View All Accounts**: Display all active accounts in tabular format
- **Calculate Total Assets**: Compute total bank holdings and account count
- **User-Friendly Menu**: Interactive console-based interface
- **Input Validation**: Error handling for invalid inputs

---

## 3. System Architecture

### 3.1 Class Diagram

```
┌──────────────────────────────────┐
│   BankAccount           │
├──────────────────────────────────┤
│ - accountNumber: String │
│ - customerName: String  │
│ - balance: double       │
│ - accountType: String   │
│ - createdDate: DateTime │
│ - transactions: List    │
├──────────────────────────────────┤
│ + getBalance()          │
│ + setBalance()          │
│ + addTransaction()      │
│ + displayDetails()      │
└──────────────────────────────────┘
         ▲
         │ uses
         │
┌──────────────────────────────────┐
│   Transaction           │
├──────────────────────────────────┤
│ - transactionId: String │
│ - type: String          │
│ - amount: double        │
│ - timestamp: DateTime   │
│ - description: String   │
├──────────────────────────────────┤
│ + getTransaction()      │
│ + displayTransaction()  │
└──────────────────────────────────┘

┌──────────────────────────────────┐
│   BankingSystem         │
├──────────────────────────────────┤
│ - accounts: Map         │
│ - nextAccountNumber: int│
├──────────────────────────────────┤
│ + createAccount()       │
│ + deposit()             │
│ + withdraw()            │
│ + transfer()            │
│ + checkBalance()        │
│ + viewHistory()         │
│ + calculateAssets()     │
└──────────────────────────────────┘
```

### 3.2 Classes Description

#### **BankAccount Class**
- Represents individual customer accounts
- Encapsulates account data and behavior
- Maintains transaction history
- Methods: getters, setters, display functions

#### **Transaction Class**
- Records individual banking transactions
- Stores transaction type, amount, and timestamp
- Unique transaction ID generation
- Methods: transaction display and data retrieval

#### **BankingSystem Class**
- Central system management
- Manages all accounts in HashMap
- Implements core banking operations
- Handles inter-account transfers and validations
- Calculates total bank assets

#### **BankingInformationSystem Class**
- Main application class
- Provides interactive menu interface
- Handles user input and validation
- Coordinates system operations

---

## 4. Technical Implementation

### 4.1 Technologies Used
- **Language**: Java
- **Data Structures**: HashMap (for account storage), ArrayList (for transaction history)
- **Date/Time**: java.time.LocalDateTime (for transaction timestamps)
- **I/O**: Scanner (for user input)

### 4.2 Key Algorithms

**Account Creation:**
```
1. Generate unique account number (ACC + counter)
2. Create BankAccount object with customer details
3. Store in HashMap with account number as key
4. Display success message and account details
```

**Money Transfer:**
```
1. Validate both accounts exist
2. Check if transfer amount is positive
3. Verify sufficient balance in source account
4. Deduct from source account
5. Add to destination account
6. Record transactions in both accounts
7. Display confirmation
```

**Transaction Recording:**
```
1. Create Transaction object with type, amount, description
2. Auto-generate transaction ID (TXN + timestamp)
3. Record timestamp (LocalDateTime.now())
4. Add to account's transaction history list
```

### 4.3 Error Handling
- Negative amount validation
- Insufficient balance checks
- Account existence verification
- Input type validation (try-catch for InputMismatchException)
- Empty account list handling

---

## 5. How to Run

### 5.1 Prerequisites
- Java Development Kit (JDK) 8 or higher
- Terminal/Command Prompt
- Text Editor or IDE (Eclipse, IntelliJ, VS Code)

### 5.2 Compilation and Execution

```bash
# Compile the Java file
javac BankingInformationSystem.java

# Run the application
java BankingInformationSystem
```

### 5.3 Usage Example

```
╔════════════════════════════════════════╗
║  Welcome to Banking Information System  ║
╚════════════════════════════════════════╝

╔════════════════ MAIN MENU ════════════════╗
║ 1. Create New Account                      ║
║ 2. Deposit Money                           ║
║ 3. Withdraw Money                          ║
║ 4. Transfer Money                          ║
║ 5. Check Balance                           ║
║ 6. View Transaction History                ║
║ 7. Display All Accounts                    ║
║ 8. Calculate Total Bank Assets             ║
║ 9. Delete Account                          ║
║ 10. Exit                                   ║
╚════════════════════════════════════════════╝

Enter your choice (1-10): 1
========== CREATE NEW ACCOUNT ==========
Enter customer name: John Doe
Account Types: 1. Savings 2. Checking 3. Business
Select account type: 1
Enter initial balance: 5000
✓ Account created successfully!
Account Number: ACC1001
```

---

## 6. Features in Detail

### 6.1 Account Operations
- **Create Account**: Generate new account with auto-incremented ID
- **View Account Details**: Display all account information
- **Check Balance**: Real-time balance inquiry
- **Delete Account**: Remove account (only if balance is zero)

### 6.2 Transaction Operations
- **Deposit**: Add money to account
- **Withdraw**: Remove money with validation
- **Transfer**: Send money between accounts
- **View History**: Complete transaction history with timestamps

### 6.3 System Operations
- **View All Accounts**: Tabular display of all accounts
- **Calculate Assets**: Total bank assets and account count
- **Input Validation**: Comprehensive error checking
- **User-Friendly Interface**: Interactive menu system

---

## 7. Code Highlights

### 7.1 Encapsulation
```java
private String accountNumber;
private double balance;
public String getAccountNumber() { return accountNumber; }
public void setBalance(double balance) { this.balance = balance; }
```

### 7.2 Collections Usage
```java
private Map<String, BankAccount> accounts = new HashMap<>();
private List<Transaction> transactionHistory = new ArrayList<>();
```

### 7.3 DateTime Handling
```java
private LocalDateTime createdDate = LocalDateTime.now();
DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
```

### 7.4 Input Validation
```java
try {
    int choice = scanner.nextInt();
    return choice;
} catch (InputMismatchException e) {
    scanner.nextLine();
    return -1;
}
```

---

## 8. Output Examples

### Example 1: Account Creation
```
✓ Account created successfully!
Account Number: ACC1001

========== ACCOUNT DETAILS ==========
Account Number: ACC1001
Customer Name: Rajesh Kumar
Account Type: Savings
Current Balance: ₹10000.00
Account Created: 2026-07-11T15:30:45
=====================================
```

### Example 2: Transaction
```
========== DEPOSIT MONEY ==========
Enter account number: ACC1001
Enter deposit amount: 5000
✓ Deposit successful!
Amount: ₹5000.0
New Balance: ₹15000.0
```

### Example 3: Transaction History
```
========== TRANSACTION HISTORY ==========
Account: Rajesh Kumar (ACC1001)
=========================================
ID: TXN1720769445000 | Type: Deposit | Amount: ₹10000.00 | Time: 2026-07-11 15:30:45 | Description: Cash deposit
ID: TXN1720769450123 | Type: Deposit | Amount: ₹5000.00 | Time: 2026-07-11 15:31:20 | Description: Cash deposit
=========================================
```

---

## 9. Learning Outcomes

This project demonstrates proficiency in:

✓ **Object-Oriented Programming**: Classes, objects, encapsulation, inheritance concepts  
✓ **Data Structures**: HashMap for efficient account lookup, ArrayList for transaction history  
✓ **Collections Framework**: Java Collections API usage  
✓ **Date/Time Handling**: LocalDateTime and DateTimeFormatter  
✓ **Exception Handling**: Try-catch blocks for input validation  
✓ **User Interface**: Interactive menu-driven console application  
✓ **Business Logic**: Banking operations and financial calculations  
✓ **Code Quality**: Clean code, proper naming conventions, documentation  
✓ **Problem Solving**: Logical implementation of complex banking scenarios  

---

## 10. Future Enhancements

Potential improvements for future versions:
- User authentication (login/password)
- Persistent data storage (file I/O or database)
- Interest calculation for savings accounts
- Loan management system
- Bill payment functionality
- Account statement generation
- Multi-user concurrent access
- GUI using Swing or JavaFX
- Transaction filtering and search
- Account statement export to PDF

---

## 11. GitHub Repository Links

**Project Code File:**  
https://github.com/achuu2006/upskillcampus/blob/main/BankingInformationSystem.java

**Project Report File:**  
https://github.com/achuu2006/upskillcampus/blob/main/BankingInformationSystem_SS_ASHWANTH_MANIKANDAN.md

---

## 12. Conclusion

The Banking Information System is a comprehensive, well-structured Java application that successfully implements core banking functionalities. It demonstrates strong understanding of OOP principles, data structures, and application development. The system is scalable, maintainable, and ready for further enhancements.

---

**Submitted by:** SS ASHWANTH MANIKANDAN  
**Date:** July 11, 2026  
**Project:** Core Java Internship and Project
