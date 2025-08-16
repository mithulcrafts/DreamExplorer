package com.example.dream_explorer;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import android.net.Uri;
import android.content.Intent;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

public class churchatridge extends AppCompatActivity {

    ImageView location,saved,unsaved,wikipedia,backbutton;
    TextView clickhere;
    LinearLayout hotels;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_churchatridge);
        location=findViewById(R.id.location2);
        location.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://maps.app.goo.gl/AwTnSm73RUc7m91s9"));
                startActivity(intent);
            }
        });
        saved=findViewById(R.id.bookmarkicon2);
        unsaved=findViewById(R.id.bookmarkedicon2);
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
        clickhere=findViewById(R.id.clickhere2);
        clickhere.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://himachal.nic.in/en-IN/christian-pilgrimages.html"));
                startActivity(intent);
            }
        });
        wikipedia=findViewById(R.id.wikipedia2);
        wikipedia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://en.wikipedia.org/wiki/Christ_Church,_Shimla"));
                startActivity(intent);
            }
        });
        hotels=findViewById(R.id.hotellayout1);
        hotels.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://www.google.com/maps/search/hotel+nearThe+Church,The+Ridge,+Shimla,+Himachal+Pradesh+map+link/@31.1047219,77.1716775,17z/data=!3m1!4b1?entry=ttu&g_ep=EgoyMDI1MDQwOS4wIKXMDSoASAFQAw%3D%3D"));
                startActivity(intent);
            }
        });
        backbutton=findViewById(R.id.imageView7);
        backbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view)
            {
                Intent intent = new Intent(churchatridge.this, shimla.class);
                startActivity(intent);
            }
        });
    }
}