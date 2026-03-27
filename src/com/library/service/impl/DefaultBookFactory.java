package com.library.service.impl;

import com.library.model.Book;
import com.library.model.BookType;
import com.library.model.EBook;
import com.library.model.HistoricalBook;
import com.library.model.PhysicalBook;
import com.library.model.RegularBook;
import com.library.service.BookFactory;

public class DefaultBookFactory implements BookFactory {

    @Override
    public Book create(String title, BookType type) {
        BookType safeType = type == null ? BookType.REGULAR : type;

        switch (safeType) {
            case EBOOK:
                return new EBook(title);
            case PHYSICAL:
                return new PhysicalBook(title);
            case HISTORICAL:
                return new HistoricalBook(title);
            case REGULAR:
            default:
                return new RegularBook(title);
        }
    }
}
