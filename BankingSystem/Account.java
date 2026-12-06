package BankingSystem;

public abstract class Account {
    protected long accountNumber;
    protected double accountBalance;

    public Account(long accountNumber, double accountBalance) {
        this.accountNumber = accountNumber;
        this.accountBalance = accountBalance;
    }

    public abstract void displayInfo();

    public abstract double yearlyBenefits();

    public void depositMoney(double amount) {
        if (amount > 0) {
            this.accountBalance += amount;
            System.out.printf("Money deposited. New balance: %.2f%n", this.accountBalance);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    public void withdrawMoney(double amount) {
        if (amount > 0 && amount <= this.accountBalance) {
            this.accountBalance -= amount;
            System.out.printf("Money withdrawn. New balance: %.2f%n", this.accountBalance);
        } else {
            System.out.println("Invalid withdrawal amount");
        }
    }
}