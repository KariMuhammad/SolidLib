package com.library.dto;

public class BorrowBookRequestDto {
    private String title;
    private String userName;
    private boolean premiumUser;

    public BorrowBookRequestDto() {
    }

    public BorrowBookRequestDto(String title, String userName, boolean premiumUser) {
        this.title = title;
        this.userName = userName;
        this.premiumUser = premiumUser;
    }

    public String getTitle() {
        return title;
    }

    public String getUserName() {
        return userName;
    }

    public boolean isPremiumUser() {
        return premiumUser;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setPremiumUser(boolean premiumUser) {
        this.premiumUser = premiumUser;
    }
}
