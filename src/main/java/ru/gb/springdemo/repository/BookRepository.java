package ru.gb.springdemo.repository;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;
import ru.gb.springdemo.model.Book;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BookRepository {

    private final List<Book> books;

    public BookRepository() {
        this.books = new ArrayList<>();
    }

    @PostConstruct
    public void generateData() {
        books.addAll(List.of(
                new Book("война и мир"),
                new Book("метрвые души"),
                new Book("чистый код")
        ));
    }

    public Book getBookById(long id) {
        return books.stream().filter(it -> it.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void save(Book book) {
        books.add(book);
    }

    public void deleteBook(long id) {
        books.removeIf(book -> book.getId() == id);
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }
}