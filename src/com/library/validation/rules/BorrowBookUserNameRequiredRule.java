package com.library.validation.rules;

import com.library.dto.BorrowBookRequestDto;
import com.library.validation.ValidationRule;

public class BorrowBookUserNameRequiredRule implements ValidationRule<BorrowBookRequestDto> {

    @Override
    public String validate(BorrowBookRequestDto target) {
        if (target == null) {
            return "Request is required.";
        }

        String userName = target.getUserName();
        if (userName == null || userName.trim().isEmpty()) {
            return "User name is required.";
        }

        return null;
    }
}
