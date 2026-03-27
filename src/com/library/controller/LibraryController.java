package com.library.controller;

import com.library.dto.AddBookRequestDto;
import com.library.dto.BorrowBookRequestDto;
import com.library.dto.OperationResultDto;
import com.library.dto.ReturnBookRequestDto;
import com.library.service.LibraryService;
import com.library.validation.Validator;

public class LibraryController {
    private final LibraryService libraryService;
    private final Validator<AddBookRequestDto> addBookValidator;
    private final Validator<BorrowBookRequestDto> borrowBookValidator;
    private final Validator<ReturnBookRequestDto> returnBookValidator;

    public LibraryController(
            LibraryService libraryService,
            Validator<AddBookRequestDto> addBookValidator,
            Validator<BorrowBookRequestDto> borrowBookValidator,
            Validator<ReturnBookRequestDto> returnBookValidator
    ) {
        this.libraryService = libraryService;
        this.addBookValidator = addBookValidator;
        this.borrowBookValidator = borrowBookValidator;
        this.returnBookValidator = returnBookValidator;
    }

    public OperationResultDto addBook(AddBookRequestDto request) {
        OperationResultDto validationResult = addBookValidator.validate(request);
        if (!validationResult.isSuccess()) {
            return validationResult;
        }
        return libraryService.addBook(request);
    }

    public OperationResultDto borrowBook(BorrowBookRequestDto request) {
        OperationResultDto validationResult = borrowBookValidator.validate(request);
        if (!validationResult.isSuccess()) {
            return validationResult;
        }
        return libraryService.borrowBook(request);
    }

    public OperationResultDto returnBook(ReturnBookRequestDto request) {
        OperationResultDto validationResult = returnBookValidator.validate(request);
        if (!validationResult.isSuccess()) {
            return validationResult;
        }
        return libraryService.returnBook(request);
    }
}
