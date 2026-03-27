package com.library.service;

import com.library.dto.AddBookRequestDto;
import com.library.dto.BorrowBookRequestDto;
import com.library.dto.OperationResultDto;
import com.library.dto.ReturnBookRequestDto;

public interface LibraryService {
    OperationResultDto addBook(AddBookRequestDto request);

    OperationResultDto borrowBook(BorrowBookRequestDto request);

    OperationResultDto returnBook(ReturnBookRequestDto request);
}
