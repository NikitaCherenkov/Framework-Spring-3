package ru.gb.springdemo.model;

public class Reader {

    public static long sequence = 1L;

    private final long id;
    private final String name;

    public Reader(String name) {
        this.id = sequence++;
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}