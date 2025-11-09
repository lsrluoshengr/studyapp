package com.example.newspaper.ch;

public class News {
    private String imageUrl;
    private String title;
    private String summary;
    private String time;
    private String source;

    public News(String imageUrl, String title, String summary, String time, String source) {
        this.imageUrl = imageUrl;
        this.title = title;
        this.summary = summary;
        this.time = time;
        this.source = source;
    }

    // Getters
    public String getImageUrl() { return imageUrl; }
    public String getTitle() { return title; }
    public String getSummary() { return summary; }
    public String getTime() { return time; }
    public String getSource() { return source; }
}