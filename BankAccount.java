public class BankAccount {
    private double balance;
    private final Object lock = new Object();

    public BankAccount(double initialBalance) {
        if (initialBalance < 0) throw new IllegalArgumentException("Баланс < 0");
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Сумма должна быть > 0");
        synchronized (lock) {
            balance += amount;
            System.out.println(Thread.currentThread().getName() + " пополнил на " + amount + ". Баланс: " + balance);
        }
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Сумма должна быть > 0");
        synchronized (lock) {
            if (balance >= amount) {
                balance -= amount;
                System.out.println(Thread.currentThread().getName() + " снял " + amount + ". Баланс: " + balance);
                return true;
            }
            System.out.println(Thread.currentThread().getName() + " отказ: недостаточно средств. Баланс: " + balance);
            return false;
        }
    }

    public double getBalance() {
        synchronized (lock) { return balance; }
    }
}