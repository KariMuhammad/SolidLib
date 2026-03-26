package com.library.model;

public enum BookType {
    REGULAR,
    EBOOK,
    PHYSICAL,
    HISTORICAL;

    public static BookType fromString(String value) {
        if (value == null || value.trim().isEmpty()) {
            return REGULAR;
        }

        String normalized = value.trim().toUpperCase();

        for (BookType type : BookType.values()) {
            if (type.name().equals(normalized)) {
                return type;
            }
        }

        return REGULAR;
    }
}
