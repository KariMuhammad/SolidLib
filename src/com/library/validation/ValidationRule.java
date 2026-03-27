package com.library.validation;

public interface ValidationRule<T> {
    String validate(T target);
}
