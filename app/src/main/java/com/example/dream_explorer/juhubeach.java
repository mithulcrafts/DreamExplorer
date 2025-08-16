package com.example.dream_explorer;

import android.annotation.SuppressLint;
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

public class juhubeach extends AppCompatActivity
{

    ImageView location,saved,unsaved,wikipedia,backbutton;
    TextView clickhere;
    LinearLayout hotels;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_juhubeach);
        location=findViewById(R.id.location2);
        location.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://maps.app.goo.gl/mBwpnm11DXxTXpMF6"));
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
                intent.setData(Uri.parse("https://mumbaisuburban.gov.in/tourist-place/juhu-beach/"));
                startActivity(intent);
            }
        });
        wikipedia=findViewById(R.id.wikipedia2);
        wikipedia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://en.wikipedia.org/wiki/Juhu#:~:text=Juhu%20Beach%20is%20located%20on,a%20destination%20for%20shooting%20films."));
                startActivity(intent);
            }
        });
        hotels=findViewById(R.id.hotellayout1);
        hotels.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://www.google.com/maps/search/hotel+near+juhu+beach/@19.0457573,72.8532325,14z/data=!3m1!4b1!4m7!2m6!5m4!5m2!4m1!1i2!11e1!6e3?entry=ttu&g_ep=EgoyMDI1MDQwOS4wIKXMDSoASAFQAw%3D%3D"));
                startActivity(intent);
            }
        });
        backbutton=findViewById(R.id.imageView7);
        backbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view)
            {
                Intent intent = new Intent(juhubeach.this, mumbai.class);
                startActivity(intent);
            }
        });
    }
}