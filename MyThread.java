public class MyThread extends Thread {
    public MyThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println(Thread.currentThread().getName() + " - " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println(Thread.currentThread().getName() + " прерван.");
                return;
            }
        }
    }

    public static void main(String[] args) {
        MyThread t1 = new MyThread("Поток-1");
        MyThread t2 = new MyThread("Поток-2");
        MyThread t3 = new MyThread("Поток-3");

        t1.start();
        t2.start();
        t3.start();
    }
}