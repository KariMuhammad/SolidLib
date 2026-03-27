package com.library.validation.rules;

import com.library.dto.BorrowBookRequestDto;
import com.library.validation.ValidationRule;

public class BorrowBookTitleRequiredRule implements ValidationRule<BorrowBookRequestDto> {

    @Override
    public String validate(BorrowBookRequestDto target) {
        if (target == null) {
            return "Request is required.";
        }

        if (target.getTitle() == null || target.getTitle().trim().isEmpty()) {
            return "Book title is required.";
        }

        return null;
    }
}
