package ru.guu.lab12;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Счётчик на AtomicInteger: incrementAndGet — одна атомарная операция
 * (CAS-цикл), поэтому внешняя блокировка не нужна.
 */
public class AtomicCounter implements Incrementable {

    private final AtomicInteger value = new AtomicInteger(0);

    @Override
    public void increment() {
        value.incrementAndGet();
    }

    @Override
    public int get() {
        return value.get();
    }
}
