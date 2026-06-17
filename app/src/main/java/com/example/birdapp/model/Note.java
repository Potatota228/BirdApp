package com.example.birdapp.model;

import com.google.firebase.Timestamp;

public class Note {
    private String noteId;
    private String userId;
    private String userEmail;
    private String birdName;
    private String comment;
    private double latitude;
    private double longitude;
    private boolean isPublished;
    private Timestamp timestamp;

    public Note() {}

    public Note(String userId, String userEmail, String birdName,
                String comment, double latitude, double longitude) {
        this.userId = userId;
        this.userEmail = userEmail;
        this.birdName = birdName;
        this.comment = comment;
        this.latitude = latitude;
        this.longitude = longitude;
        this.isPublished = false;
        this.timestamp = Timestamp.now();
    }

    public String getNoteId() { return noteId; }
    public void setNoteId(String noteId) { this.noteId = noteId; }
    public String getUserId() { return userId; }
    public String getUserEmail() { return userEmail; }
    public String getBirdName() { return birdName; }
    public String getComment() { return comment; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public boolean isPublished() { return isPublished; }
    public void setPublished(boolean published) { isPublished = published; }
    public Timestamp getTimestamp() { return timestamp; }
}