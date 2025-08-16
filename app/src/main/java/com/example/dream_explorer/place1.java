package com.example.dream_explorer;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.net.Uri;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

public class place1 extends AppCompatActivity {

    ImageView location,saved,unsaved,wikipedia;
    TextView clickhere;
    LinearLayout hotels;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_place1);
        location=findViewById(R.id.location1);
        location.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://maps.app.goo.gl/aefZpHHvqhnVBUNP8"));
                startActivity(intent);
            }
        });
        saved=findViewById(R.id.bookmarkicon1);
        unsaved=findViewById(R.id.bookmarkedicon1);
        saved.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saved.setVisibility(View.GONE);
                unsaved.setVisibility(View.VISIBLE);
            }
        });
        unsaved.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                unsaved.setVisibility(View.GONE);
                saved.setVisibility(View.VISIBLE);
            }
        });
        clickhere=findViewById(R.id.clickhere1);
        clickhere.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://www.tirumala.org/"));
                startActivity(intent);
            }
        });
        wikipedia=findViewById(R.id.wikipedia1);
        wikipedia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://en.wikipedia.org/wiki/Kapila_Theertham"));
                startActivity(intent);
            }
        });
        hotels=findViewById(R.id.hotellayout);
        hotels.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://en.wikipedia.org/wiki/Venkateswara_Temple,_Tirumala"));
                startActivity(intent);
            }
        });
    }
}