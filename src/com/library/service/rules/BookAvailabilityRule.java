package com.library.service.rules;

import com.library.model.Book;
import com.library.model.User;

public class BookAvailabilityRule implements BorrowRule {

    @Override
    public boolean supports(Book book) {
        return true;
    }

    @Override
    public boolean isAllowed(Book book, User user) {
        return book != null && book.isAvailable();
    }

    @Override
    public String getFailureMessage(Book book, User user) {
        if (book == null) {
            return "Book not found.";
        }

        if (!book.isAvailable()) {
            return book.getTitle() + " is not available.";
        }

        return "";
    }
}
