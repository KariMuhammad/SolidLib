package com.library.validation;

import com.library.dto.OperationResultDto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RuleBasedValidator<T> implements Validator<T> {
    private final List<ValidationRule<T>> rules;

    public RuleBasedValidator() {
        this.rules = new ArrayList<>();
    }

    public RuleBasedValidator(List<ValidationRule<T>> rules) {
        if (rules == null) {
            this.rules = new ArrayList<>();
            return;
        }
        this.rules = new ArrayList<>(rules);
    }

    public RuleBasedValidator<T> addRule(ValidationRule<T> rule) {
        if (rule == null) {
            throw new IllegalArgumentException("rule cannot be null");
        }
        rules.add(rule);
        return this;
    }

    public RuleBasedValidator<T> addRules(List<ValidationRule<T>> newRules) {
        if (newRules == null) {
            return this;
        }
        for (ValidationRule<T> rule : newRules) {
            addRule(rule);
        }
        return this;
    }

    @Override
    public OperationResultDto validate(T target) {
        List<String> errors = new ArrayList<>();

        for (ValidationRule<T> rule : rules) {
            String error = rule.validate(target);
            if (error != null && !error.trim().isEmpty()) {
                errors.add(error.trim());
            }
        }

        if (errors.isEmpty()) {
            return OperationResultDto.success("Validation passed");
        }

        return OperationResultDto.failure(String.join(", ", errors));
    }

    public List<ValidationRule<T>> getRules() {
        return Collections.unmodifiableList(rules);
    }
}
