package com.example.lonelytwitter;
import java.util.Date;

public class Optimistic extends Mood {
    public Optimistic() {
        super();
    }
    public Optimistic(Date date) {
        super(date);
    }
    @Override
    public String MoodType() {
        return "Sad";
    }
}
