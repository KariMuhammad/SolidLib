package com.library.repository.impl;

import com.library.model.Book;
import com.library.repository.BookRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryBookRepository implements BookRepository {
    private final List<Book> books = new ArrayList<>();

    @Override
    public void save(Book book) {
        books.add(book);
    }

    @Override
    public Optional<Book> findByTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            return Optional.empty();
        }

        for (Book book : books) {
            if (book.getTitle() != null && book.getTitle().equalsIgnoreCase(title.trim())) {
                return Optional.of(book);
            }
        }

        return Optional.empty();
    }

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(books);
    }
}
