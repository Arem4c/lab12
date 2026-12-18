public class MyRunnable implements Runnable {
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
        Thread t1 = new Thread(new MyRunnable(), "Runnable-1");
        Thread t2 = new Thread(new MyRunnable(), "Runnable-2");
        Thread t3 = new Thread(new MyRunnable(), "Runnable-3");

        t1.start();
        t2.start();
        t3.start();
    }
}