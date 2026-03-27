package com.library.validation.rules;

import com.library.dto.ReturnBookRequestDto;
import com.library.validation.ValidationRule;

public class ReturnBookTitleRequiredRule implements ValidationRule<ReturnBookRequestDto> {

    @Override
    public String validate(ReturnBookRequestDto target) {
        if (target == null) {
            return "Request is required.";
        }

        if (target.getTitle() == null || target.getTitle().trim().isEmpty()) {
            return "Title is required.";
        }

        return null;
    }
}
