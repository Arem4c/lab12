public class WithdrawThread extends Thread {
    private final BankAccount account;
    private final double amount;

    public WithdrawThread(BankAccount account, double amount, String name) {
        super(name);
        this.account = account;
        this.amount = amount;
    }

    @Override
    public void run() {
        account.withdraw(amount);
    }
}