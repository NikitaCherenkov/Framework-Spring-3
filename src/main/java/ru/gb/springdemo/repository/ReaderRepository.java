package ru.gb.springdemo.repository;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;
import ru.gb.springdemo.model.Reader;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ReaderRepository {

    private final List<Reader> readers;

    public ReaderRepository() {
        this.readers = new ArrayList<>();
    }

    @PostConstruct
    public void generateData() {
        readers.addAll(List.of(
                new Reader("Игорь"),
                new Reader("Анна"),
                new Reader("Петр")
        ));
    }

    public Reader getReaderById(long id) {
        return readers.stream().filter(it -> it.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void save(Reader reader) {
        readers.add(reader);
    }

    public void deleteReader(long id) {
        readers.removeIf(reader -> reader.getId() == id);
    }

    public List<Reader> getAllReaders() {
        return new ArrayList<>(readers);
    }
}