package com.example.medianotesapp;

public class NoteModel {
    private int id;
    private String title;
    private String description;
    private String imagePath;
    private String date;
    private String reminderFlag;

    public NoteModel(int id, String title, String description, String imagePath, String date, String reminderFlag) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.imagePath = imagePath;
        this.date = date;
        this.reminderFlag = reminderFlag;
    }

    public NoteModel(String title, String description, String imagePath, String date, String reminderFlag) {
        this.title = title;
        this.description = description;
        this.imagePath = imagePath;
        this.date = date;
        this.reminderFlag = reminderFlag;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getImagePath() { return imagePath; }
    public String getDate() { return date; }
    public String getReminderFlag() { return reminderFlag; }
}
