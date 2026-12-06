package BankingSystem;

public class Test {
    public static void main(String[] args) {
        Account[] accounts = new Account[2];
        accounts[0] = new CurrentAccount(33333, 5000000);
        accounts[1] = new SavingAccount(44444, 5000000, 5);

        for (int i = 0; i < accounts.length; i++) {
            accounts[i].depositMoney(4000);
            accounts[i].withdrawMoney(500);
            accounts[i].displayInfo();
        }
    }
}