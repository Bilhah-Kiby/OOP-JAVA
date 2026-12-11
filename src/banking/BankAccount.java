package banking;

public class BankAccount {
    //Private attributesd for encapsulation
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance; 

    //1.Default constructor
    public BankAccount() {
        this.accountNumber ="UNKNOWN";
        this.accountHolder ="Unnamed Holder";
        this.accountType ="Savings";
        this.balance = 0.0;
    }

    //2. Paaremeterized constructor with validation
    public BankAccount(String accountNumber, String accountHolder, String accountType, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.accountType = accountType;
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Initial balance cannot be negative. Setting balance to 0.");
            this.balance = 0.0;
        }
    }

    //3. Getters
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

//4. Appropriate setters with validation
public void setAccountNumber(String accountNumber) {
        if (accountNumber != null && !accountNumber.trim().isEmpty()) {
            this.accountNumber = accountNumber;
        } else {
            System.out.println("Error: Account number cannot be empty.");
        }
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder != null && !accountHolder.trim().isEmpty()) {
            this.accountHolder = accountHolder;
        } else {
            System.out.println("Error: Account holder name cannot be empty.");
        }
    }

    public void setAccountType(String accountType) {
        if (accountType != null && (accountType.equalsIgnoreCase("Savings") || accountType.equalsIgnoreCase("Current"))) {
            this.accountType = accountType;
        } else {
            System.out.println("Error: Account type must be 'Savings' or 'Current'.");
        }
    }

    // 5. Deposit method with validation
    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("Deposited " + amount + " into " + accountNumber + ". New balance: " + balance);
        } else {
            System.out.println("Error: Invalid deposit amount. Please enter a positive value.");
        }
    }

    // 6. Withdraw method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal (" + amount + "): Withdrawal amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Insufficient funds for " + accountNumber + ": Cannot withdraw " + amount + " (Available: " + balance + ").");
        } else {
            balance -= amount;
            System.out.println("Withdrew " + amount + " from " + accountNumber + ". New balance: " + balance);
        }
    }

    // 7. Display account details
    public void displayAccountDetails() {
        System.out.println("------------------------------------");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + accountType);
        System.out.println("Balance        : " + balance);
        System.out.println("------------------------------------");
    }
}