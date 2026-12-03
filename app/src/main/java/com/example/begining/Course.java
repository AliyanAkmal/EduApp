package com.example.begining;

public class Course {

    private int id;
    private String title;
    private String instructor;
    private String category;
    private int progress;
    private String description;

    public Course() {
    }

    public Course(int id, String title, String instructor, String category, int progress, String description) {
        this.id = id;
        this.title = title;
        this.instructor = instructor;
        this.category = category;
        this.progress = progress;
        this.description = description;
    }

    public Course(String title, String instructor, String category, int progress, String description) {
        this.title = title;
        this.instructor = instructor;
        this.category = category;
        this.progress = progress;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getProgress() {
        return progress;
    }

    public void setProgress(int progress) {
        this.progress = progress;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
