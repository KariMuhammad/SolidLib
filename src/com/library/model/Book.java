package com.library.model;

public abstract class Book {
    private final String title;
    private boolean available;

    protected Book(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("title cannot be empty");
        }
        this.title = title.trim();
        this.available = true;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }

    public boolean borrow(User user) {
        if (user == null) {
            throw new IllegalArgumentException("user cannot be null");
        }

        if (!available) {
            return false;
        }

        available = false;
        return true;
    }

    public boolean returnBook() {
        if (available) {
            return false;
        }

        available = true;
        return true;
    }
}
