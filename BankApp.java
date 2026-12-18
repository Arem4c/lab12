public class BankApp {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount(1000);

        DepositThread depositThread = new DepositThread(account, 200, "Поток-Пополнение");
        WithdrawThread withdrawThread = new WithdrawThread(account, 100, "Поток-Снятие");

        depositThread.start();
        withdrawThread.start();

        depositThread.join();
        withdrawThread.join();

        System.out.println("Итоговый баланс: " + account.getBalance());
    }
}