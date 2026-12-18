package ru.guu.lab12;

/**
 * Счётчик с синхронизированным методом.
 * synchronized защищает и чтение, и изменение count одной блокировкой (монитором объекта).
 */
public class Counter implements Incrementable {

    private int count;

    @Override
    public synchronized void increment() {
        count++;
    }

    @Override
    public synchronized int get() {
        return count;
    }
}
