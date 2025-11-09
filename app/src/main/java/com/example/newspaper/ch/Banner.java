// Banner.java
package com.example.newspaper.ch;

public class Banner {
    private String imageUrl;
    private String title;
    private String linkUrl;

    public Banner(String imageUrl, String title, String linkUrl) {
        this.imageUrl = imageUrl;
        this.title = title;
        this.linkUrl = linkUrl;
    }

    // Getters
    public String getImageUrl() { return imageUrl; }
    public String getTitle() { return title; }
    public String getLinkUrl() { return linkUrl; }
}
