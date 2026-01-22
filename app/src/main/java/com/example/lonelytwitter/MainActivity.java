package com.example.lonelytwitter;
import java.util.ArrayList;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Tweet normalTweet = new NormalTweet("I am starting to Like SE");
        Tweet importantTweet = new ImportantTweet("Android Studio is bad :(");

        Mood happy = new Happy();
        ArrayList<Mood> moodList = new ArrayList<>();
        moodList.add(happy);

        for (Mood m : moodList) {
            System.out.println("Mood: " + m.MoodType() + " Date: " + m.getDate());
        }

    }
}