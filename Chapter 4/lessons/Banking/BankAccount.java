/**
 * Write a description of class BankAccount here.
 *
 * @Rohan Grover
 * @11/4/2026
 */

//step 1: class header
public class BankAccount
{
    //step 2: create the class variables
    //encapsulated instance data
    private String accountHolder;
    private double balance;
    private int transactionCount;
    
    //constant definition
    private static final double MIN_BALANCE = 0.0;
    
    //step 3: create the class constructors
    //default constructors
    public BankAccount() {
        //this refers to the current instance of the class (object)
        this.accountHolder = "Unnamed";
        this.balance = 0.0;
        this.transactionCount = 0;
    }
    
    //overloaded constructor with parameter
    public BankAccount(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        if (initialBalance >= BankAccount.MIN_BALANCE) {
            this.balance = initialBalance;
        }
        else {
            this.balance = BankAccount.MIN_BALANCE;
        }
        this.transactionCount = 0;
    }
    
    public double getBalance() {
        return this.balance;
    }
    
    //withdraw the given amount
    //mutator method (method that changes class vars)
    public boolean withdraw(double amount){
        if (amount > 0 && balance >= amount) {
            this.balance -= amount;
            this.transactionCount++;
            return true;
        }
        return false;
    }
    
    //adds interest to the account balance (mutator method)
    public void applyInterest(double annualRate, int months) {
        double monthlyRate = (annualRate / 100.0) / 12.0;
        for (int m = 1; m <= months; m++) {
            this.balance += this.balance * monthlyRate;
        }
    }
    
    //the toString method teremines what a string is returned when you try to print a BankAccount object
    public String toString() {
        return "Account: " + this.accountHolder + " | Balance: $" + String.format("%.2f", this.balance + " | Transactions: " + this.transactionCount);
    }
}
