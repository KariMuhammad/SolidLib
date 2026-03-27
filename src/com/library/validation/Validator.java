package com.library.validation;

import com.library.dto.OperationResultDto;

public interface Validator<T> {
    OperationResultDto validate(T target);
}
