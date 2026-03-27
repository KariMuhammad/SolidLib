package com.library.service.rules;

import com.library.model.Book;
import com.library.model.User;

public interface BorrowRule {
    boolean supports(Book book);

    boolean isAllowed(Book book, User user);

    String getFailureMessage(Book book, User user);
}
