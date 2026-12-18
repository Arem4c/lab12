public class DepositThread extends Thread {
    private final BankAccount account;
    private final double amount;

    public DepositThread(BankAccount account, double amount, String name) {
        super(name);
        this.account = account;
        this.amount = amount;
    }

    @Override
    public void run() {
        account.deposit(amount);
    }
}