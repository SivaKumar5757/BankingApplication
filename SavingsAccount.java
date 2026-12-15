public class SavingsAccount {
    private String accountNumber;
    private double interestRate;

    public SavingsAccount(String accountNumber, double interestRate) {
        this.accountNumber = accountNumber;
        this.interestRate = interestRate;
    }

    public void displaySavingsInfo() {
        System.out.println("Savings Account: " + accountNumber + " | Interest Rate: " + interestRate + "%");
    }
}
