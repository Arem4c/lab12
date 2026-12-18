package ru.guu.lab12;

import java.util.concurrent.locks.ReentrantLock;

/**
 * Счётчик на ReentrantLock. Блокировка снимается в finally,
 * иначе при исключении она осталась бы захваченной навсегда.
 */
public class LockCounter implements Incrementable {

    private final ReentrantLock lock = new ReentrantLock();
    private int count;

    @Override
    public void increment() {
        lock.lock();
        try {
            count++;
        } finally {
            lock.unlock();
        }
    }

    @Override
    public int get() {
        lock.lock();
        try {
            return count;
        } finally {
            lock.unlock();
        }
    }
}
