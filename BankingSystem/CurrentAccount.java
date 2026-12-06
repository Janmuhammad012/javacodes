package BankingSystem;

public class CurrentAccount extends Account {

    public CurrentAccount(long accountNumber, double accountBalance) {
        super(accountNumber, accountBalance);
    }

    @Override
    public double yearlyBenefits() {
        return this.accountBalance * 2 / 100;
    }

    @Override
    public void displayInfo() {
        double serviceCharge = yearlyBenefits();
        double finalBalance = this.accountBalance - serviceCharge;

        System.out.println("------- Current Account Info -------");
        System.out.println("Account Number : " + this.accountNumber);
        System.out.printf("Account Balance: %.2f%n", this.accountBalance);
        System.out.printf("Service Charge : %.2f%n", serviceCharge);
        System.out.printf("Final Balance  : %.2f%n", finalBalance);
    }
}