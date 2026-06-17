package com.example.birdapp.model;

public class BirdPhoto {
    private String filename;
    private String caption;

    public BirdPhoto() {}

    public BirdPhoto(String filename, String caption) {
        this.filename = filename;
        this.caption = caption;
    }

    public String getFilename() { return filename; }
    public String getCaption() { return caption; }
}