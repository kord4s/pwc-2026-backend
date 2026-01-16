package com.example.pwc2026.security;

public class FirebaseUser {
    private String uid;
    private String email;
    private boolean admin;

    public String getUid() {
        return uid;
    }

    public String getEmail() {
        return email;
    }

    public boolean isAdmin() {
        return admin;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAdmin(boolean admin) {
        this.admin = admin;
    }

    public FirebaseUser(String uid, String email, boolean admin) {
        this.uid = uid;
        this.email = email;
        this.admin = admin;
    }
}
