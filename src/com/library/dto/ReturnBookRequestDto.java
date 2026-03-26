package com.library.dto;

public class ReturnBookRequestDto {
    private String title;

    public ReturnBookRequestDto() {
    }

    public ReturnBookRequestDto(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
