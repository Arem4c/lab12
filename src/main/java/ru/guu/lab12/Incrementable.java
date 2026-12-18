package ru.guu.lab12;

/** Общий интерфейс счётчиков, чтобы опыты запускались одинаково. */
public interface Incrementable {

    void increment();

    int get();
}
