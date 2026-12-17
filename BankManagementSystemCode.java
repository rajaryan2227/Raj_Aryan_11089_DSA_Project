import java.util.*;

// ===============================
// BankAccount Class
// ===============================
class BankAccount {
    private String accountNo;
    private String holderName;
    private double balance;

    public BankAccount(String accountNo, String holderName) {
        this.accountNo = accountNo;
        this.holderName = holderName;
        this.balance = 0.0;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public void display() {
        System.out.printf(
            "Account No: %s | Name: %s | Balance: Rs. %.2f%n",
            accountNo, holderName, balance
        );
    }
}

// ===============================
// Transaction Class
// ===============================
class Transaction {
    private String type;
    private double amount;
    private String accountNo;

    public Transaction(String type, double amount, String accountNo) {
        this.type = type;
        this.amount = amount;
        this.accountNo = accountNo;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public String getDetails() {
        return type + " of Rs. " + amount
                + " | Account: " + accountNo;
    }

    @Override
    public String toString() {
        return getDetails();
    }
}

// ===============================
// BankManager Class
// ===============================
class BankManager {

    private LinkedList<BankAccount> accounts;
    private Queue<Transaction> transactions;
    private Stack<String> history;
    private HashMap<String, BankAccount> accountIndex;

    public BankManager() {
        accounts = new LinkedList<>();
        transactions = new LinkedList<>();
        history = new Stack<>();
        accountIndex = new HashMap<>();
    }

    // Create new account
    public void createAccount(String accountNo, String holderName) {

        if (accountIndex.containsKey(accountNo)) {
            System.out.println("Account already exists!");
            return;
        }

        BankAccount account =
            new BankAccount(accountNo, holderName);

        accounts.add(account);
        accountIndex.put(accountNo, account);

        history.push("Created account: " + accountNo);

        System.out.println(
            "Account Created: " + accountNo + " | " + holderName
        );
    }

    // Search account using HashMap
    public BankAccount findAccount(String accountNo) {
        return accountIndex.get(accountNo);
    }

    // Display all accounts
    public void displayAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }

        System.out.println("\n========== ACCOUNT DETAILS ==========");

        for (BankAccount account : accounts) {
            account.display();
        }
    }

    // Search and display account
    public void searchAccount(String accountNo) {

        BankAccount account = findAccount(accountNo);

        if (account != null) {
            System.out.println("\nAccount Found:");
            account.display();
        } else {
            System.out.println("Account not found!");
        }
    }

    // Add deposit request to Queue
    public void deposit(String accountNo, double amount) {

        if (findAccount(accountNo) == null) {
            System.out.println("Account not found!");
            return;
        }

        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }

        transactions.offer(
            new Transaction("Deposit", amount, accountNo)
        );

        System.out.println("Deposit request added to Queue.");
    }

    // Add withdrawal request to Queue
    public void withdraw(String accountNo, double amount) {

        if (findAccount(accountNo) == null) {
            System.out.println("Account not found!");
            return;
        }

        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }

        transactions.offer(
            new Transaction("Withdraw", amount, accountNo)
        );

        System.out.println("Withdrawal request added to Queue.");
    }

    // Process transactions in FIFO order
    public void processQueue() {

        if (transactions.isEmpty()) {
            System.out.println("No pending transactions!");
            return;
        }

        System.out.println("\nProcessing Transactions...");

        while (!transactions.isEmpty()) {

            Transaction transaction = transactions.poll();

            BankAccount account =
                findAccount(transaction.getAccountNo());

            if (account == null) {
                System.out.println("Account not found!");
                continue;
            }

            double amount = transaction.getAmount();

            if (transaction.getType().equals("Deposit")) {

                account.deposit(amount);

                String action = "Deposit of Rs. " + amount
                        + " | Account: "
                        + account.getAccountNo();

                history.push(action);

                System.out.printf(
                    "Deposit Successful: Rs. %.2f%n", amount
                );

            } else if (transaction.getType().equals("Withdraw")) {

                if (account.withdraw(amount)) {

                    String action = "Withdrawal of Rs. " + amount
                            + " | Account: "
                            + account.getAccountNo();

                    history.push(action);

                    System.out.printf(
                        "Withdrawal Successful: Rs. %.2f%n", amount
                    );

                } else {
                    System.out.println(
                        "Insufficient Balance! Withdrawal Failed."
                    );
                }
            }
        }

        System.out.println("All transactions processed.");
    }

    // Display recent operation history using Stack
    public void showHistory() {

        if (history.isEmpty()) {
            System.out.println("No operation history available.");
            return;
        }

        System.out.println("\n========== RECENT HISTORY ==========");

        for (int i = history.size() - 1; i >= 0; i--) {
            System.out.println(history.get(i));
        }
    }
}

// ===============================
// Main Class
// ===============================
public class BankManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankManager bank = new BankManager();

        int choice;

        do {

            System.out.println("\n==================================");
            System.out.println("       BANK MANAGEMENT SYSTEM");
            System.out.println("==================================");

            System.out.println("1. Create Account");
            System.out.println("2. Display Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Deposit");
            System.out.println("5. Withdraw");
            System.out.println("6. Process Transaction Queue");
            System.out.println("7. Show Recent History");
            System.out.println("8. Exit");

            System.out.print("\nEnter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid choice!");
                choice = 0;
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter Account Number: ");
                    String accountNo = sc.nextLine();

                    System.out.print("Enter Account Holder Name: ");
                    String name = sc.nextLine();

                    bank.createAccount(accountNo, name);
                    break;

                case 2:
                    bank.displayAccounts();
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    String searchNo = sc.nextLine();

                    bank.searchAccount(searchNo);
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    String depositNo = sc.nextLine();

                    System.out.print("Enter Deposit Amount: ");

                    try {
                        double depositAmount =
                            Double.parseDouble(sc.nextLine());

                        bank.deposit(depositNo, depositAmount);

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    String withdrawNo = sc.nextLine();

                    System.out.print("Enter Withdrawal Amount: ");

                    try {
                        double withdrawAmount =
                            Double.parseDouble(sc.nextLine());

                        bank.withdraw(withdrawNo, withdrawAmount);

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount!");
                    }
                    break;

                case 6:
                    bank.processQueue();
                    break;

                case 7:
                    bank.showHistory();
                    break;

                case 8:
                    System.out.println(
                        "Thank you for using Bank Management System!"
                    );
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}
