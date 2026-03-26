package com.library.dto;

public class OperationResultDto {
    private final boolean success;
    private final String message;

    public OperationResultDto(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public static OperationResultDto success(String message) {
        return new OperationResultDto(true, message);
    }

    public static OperationResultDto failure(String message) {
        return new OperationResultDto(false, message);
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }
}
