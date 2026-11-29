package com.pakt.pwdb;

public class PasswordEntry {

    private String title;
    private String password;
    private String description;

    public PasswordEntry(String title, String password, String description) {
        this.title = title;
        this.password = password;
        this.description = description;
    }

    public PasswordEntry() {}

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String toString() {
        return "[title=" + title + ", password=" + password + ", description=" + description + "]";
    }
}
