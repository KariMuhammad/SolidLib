package com.library.service.impl;

import com.library.dto.AddBookRequestDto;
import com.library.dto.BorrowBookRequestDto;
import com.library.dto.OperationResultDto;
import com.library.dto.ReturnBookRequestDto;
import com.library.model.Book;
import com.library.model.BookType;
import com.library.model.User;
import com.library.repository.BookRepository;
import com.library.service.BookFactory;
import com.library.service.LibraryService;
import com.library.service.rules.BorrowRule;
import com.library.validation.Validator;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DefaultLibraryService implements LibraryService {
    private final BookRepository bookRepository;
    private final BookFactory bookFactory;
    private final Validator<AddBookRequestDto> addBookValidator;
    private final Validator<BorrowBookRequestDto> borrowBookValidator;
    private final Validator<ReturnBookRequestDto> returnBookValidator;
    private final List<BorrowRule> borrowRules;

    public DefaultLibraryService(
            BookRepository bookRepository,
            BookFactory bookFactory,
            Validator<AddBookRequestDto> addBookValidator,
            Validator<BorrowBookRequestDto> borrowBookValidator,
            Validator<ReturnBookRequestDto> returnBookValidator,
            List<BorrowRule> borrowRules
    ) {
        this.bookRepository = bookRepository;
        this.bookFactory = bookFactory;
        this.addBookValidator = addBookValidator;
        this.borrowBookValidator = borrowBookValidator;
        this.returnBookValidator = returnBookValidator;
        this.borrowRules = borrowRules == null ? new ArrayList<>() : new ArrayList<>(borrowRules);
    }

    @Override
    public OperationResultDto addBook(AddBookRequestDto request) {
        OperationResultDto validation = addBookValidator.validate(request);
        if (!validation.isSuccess()) {
            return validation;
        }

        String title = request.getTitle().trim();
        Optional<Book> existing = bookRepository.findByTitle(title);
        if (existing.isPresent()) {
            return OperationResultDto.failure("Book already exists.");
        }

        BookType type = BookType.fromString(request.getType());
        Book book = bookFactory.create(title, type);
        bookRepository.save(book);

        return OperationResultDto.success("Book added.");
    }

    @Override
    public OperationResultDto borrowBook(BorrowBookRequestDto request) {
        OperationResultDto validation = borrowBookValidator.validate(request);
        if (!validation.isSuccess()) {
            return validation;
        }

        String title = request.getTitle().trim();
        Optional<Book> bookOptional = bookRepository.findByTitle(title);
        if (!bookOptional.isPresent()) {
            return OperationResultDto.failure("Book not found.");
        }

        Book book = bookOptional.get();
        User user = new User(request.getUserName().trim(), request.isPremiumUser());

        for (BorrowRule rule : borrowRules) {
            if (rule.supports(book) && !rule.isAllowed(book, user)) {
                return OperationResultDto.failure(rule.getFailureMessage(book, user));
            }
        }

        boolean borrowed = book.borrow(user);
        if (!borrowed) {
            return OperationResultDto.failure(book.getTitle() + " is not available.");
        }

        return OperationResultDto.success(user.getName() + " " + book.getTitle() + " has been borrowed.");
    }

    @Override
    public OperationResultDto returnBook(ReturnBookRequestDto request) {
        OperationResultDto validation = returnBookValidator.validate(request);
        if (!validation.isSuccess()) {
            return validation;
        }

        String title = request.getTitle().trim();
        Optional<Book> bookOptional = bookRepository.findByTitle(title);
        if (!bookOptional.isPresent()) {
            return OperationResultDto.failure("Book not found.");
        }

        Book book = bookOptional.get();
        boolean returned = book.returnBook();
        if (!returned) {
            return OperationResultDto.failure(book.getTitle() + " is already available.");
        }

        return OperationResultDto.success(book.getTitle() + " has been returned.");
    }
}
