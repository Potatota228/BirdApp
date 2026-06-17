package com.example.birdapp.model;

public class UserProfile {
    private String userId;
    private String email;
    private boolean isAdmin;

    public UserProfile() {}

    public UserProfile(String userId, String email) {
        this.userId = userId;
        this.email = email;
        this.isAdmin = false;
    }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public boolean isAdmin() { return isAdmin; }
    public void setAdmin(boolean admin) { isAdmin = admin; }

    // Этот геттер нужен чтобы Firestore нашёл поле isAdmin
    public boolean getIsAdmin() { return isAdmin; }
    public void setIsAdmin(boolean admin) { isAdmin = admin; }
}