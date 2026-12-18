public class CounterComparison {

    private static void runTest(Runnable task) throws InterruptedException {
        Thread[] threads = new Thread[10];
        for (int i = 0; i < 10; i++) {
            threads[i] = new Thread(() -> { for (int j = 0; j < 1000; j++) task.run(); });
            threads[i].start();
        }
        for (Thread t : threads) t.join();
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== 10 × 1000 = 10000 (3 раза) ===");
        for (int run = 1; run <= 3; run++) {
            SyncCounter s = new SyncCounter();
            runTest(s::increment);
            System.out.println("Попытка " + run + " (synchronized): ожидалось 10000, получено " + s.getCount());

            AtomicCounter a = new AtomicCounter();
            runTest(a::increment);
            System.out.println("Попытка " + run + " (AtomicInteger): ожидалось 10000, получено " + a.getCount());
        }

        System.out.println("\n=== 3 × 7 = 21 (3 раза) ===");
        for (int run = 1; run <= 3; run++) {
            SyncCounter s = new SyncCounter();
            runTest(() -> { for (int i = 0; i < 7; i++) s.increment(); });
            System.out.println("Попытка " + run + " (synchronized): ожидалось 21, получено " + s.getCount());

            AtomicCounter a = new AtomicCounter();
            runTest(() -> { for (int i = 0; i < 7; i++) a.increment(); });
            System.out.println("Попытка " + run + " (AtomicInteger): ожидалось 21, получено " + a.getCount());
        }

        System.out.println("\n=== Новый объект: нет накопления ===");
        SyncCounter freshS = new SyncCounter();
        runTest(freshS::increment);
        System.out.println("Новый SyncCounter: " + freshS.getCount());

        AtomicCounter freshA = new AtomicCounter();
        runTest(freshA::increment);
        System.out.println("Новый AtomicCounter: " + freshA.getCount());
    }
}