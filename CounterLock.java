import java.util.concurrent.locks.ReentrantLock;

public class CounterLock {
    private int count = 0;
    private final ReentrantLock lock = new ReentrantLock();

    public void increment() {
        lock.lock();
        try { count++; } finally { lock.unlock(); }
    }
    public int getCount() { return count; }

    public static void main(String[] args) throws InterruptedException {
        CounterLock counter = new CounterLock();
        Thread[] threads = new Thread[10];
        for (int i = 0; i < 10; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) counter.increment();
            });
            threads[i].start();
        }
        for (Thread t : threads) t.join();
        System.out.println("Final count (ReentrantLock): " + counter.getCount());
    }
}