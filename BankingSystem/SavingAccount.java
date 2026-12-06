package BankingSystem;

public class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(long accountNumber, double accountBalance, double interestRate) {
        super(accountNumber, accountBalance);
        this.interestRate = interestRate;
    }

    @Override
    public double yearlyBenefits() {
        return this.accountBalance * this.interestRate / 100;
    }

    @Override
    public void displayInfo() {
        double yearlyInterest = yearlyBenefits();
        double finalBalance = this.accountBalance + yearlyInterest;

        System.out.println("------- Saving Account Info -------");
        System.out.println("Account Number : " + this.accountNumber);
        System.out.printf("Account Balance: %.2f%n", this.accountBalance);
        System.out.printf("Yearly Interest: %.2f%n", yearlyInterest);
        System.out.printf("Final Balance  : %.2f%n", finalBalance);
    }
}