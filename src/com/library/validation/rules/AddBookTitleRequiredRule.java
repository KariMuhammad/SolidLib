package com.library.validation.rules;

import com.library.dto.AddBookRequestDto;
import com.library.validation.ValidationRule;

public class AddBookTitleRequiredRule implements ValidationRule<AddBookRequestDto> {

    @Override
    public String validate(AddBookRequestDto target) {
        if (target == null || target.getTitle() == null || target.getTitle().trim().isEmpty()) {
            return "Title is required.";
        }
        return null;
    }
}
