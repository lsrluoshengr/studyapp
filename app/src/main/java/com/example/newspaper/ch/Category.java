package com.example.newspaper.ch;

public class Category {
    private String name;
    private String iconUrl;
    private String categoryId;

    public Category(String name, String iconUrl, String categoryId) {
        this.name = name;
        this.iconUrl = iconUrl;
        this.categoryId = categoryId;
    }

    // Getters
    public String getName() { return name; }
    public String getIconUrl() { return iconUrl; }
    public String getCategoryId() { return categoryId; }
}