package com.example.lonelytwitter;
import java.util.Date;

public abstract class Tweet implements Tweetable {

    private Date date;
    private String message;

    // Constructor with only message
    public Tweet(String message) {
        this.date = new Date(); // current date/time
        this.message = message;
    }

    // Constructor with date and message
    public Tweet(Date date, String message) {
        this.date = date;
        this.message = message;
    }

    // Getters and setters
    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    // Abstract method
    public abstract Boolean isImportant();
}
