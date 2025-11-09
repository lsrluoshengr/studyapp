package com.example.newspaper.ch;

public class Course {
    private String imageUrl;
    private String title;
    private String teacher;
    private String level;
    private float score;

    public Course(String imageUrl, String title, String teacher, String level, float score) {
        this.imageUrl = imageUrl;
        this.title = title;
        this.teacher = teacher;
        this.level = level;
        this.score = score;
    }

    // Getters
    public String getImageUrl() { return imageUrl; }
    public String getTitle() { return title; }
    public String getTeacher() { return teacher; }
    public String getLevel() { return level; }
    public float getScore() { return score; }
}