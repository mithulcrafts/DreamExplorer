package com.example.dream_explorer;

import androidx.appcompat.app.AppCompatActivity;

public class City extends AppCompatActivity {
    private String name;
    private int imageResId;

    public City(String name, int imageResId) {
        this.name = name;
        this.imageResId = imageResId;
    }

    public String getName() {
        return name;
    }

    public int getImageResId() {
        return imageResId;
    }
}