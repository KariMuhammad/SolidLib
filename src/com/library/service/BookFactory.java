package com.library.service;

import com.library.model.Book;
import com.library.model.BookType;

public interface BookFactory {
    Book create(String title, BookType type);
}
