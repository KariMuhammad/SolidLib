package com.library.dto;

public class AddBookRequestDto {
    private String title;
    private String type;

    public AddBookRequestDto() {
    }

    public AddBookRequestDto(String title, String type) {
        this.title = title;
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }
}
