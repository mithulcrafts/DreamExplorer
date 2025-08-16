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

public class ramojifilmcity extends AppCompatActivity {

    ImageView location,saved,unsaved,wikipedia,backbutton;
    TextView clickhere;
    LinearLayout hotels;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ramojifilmcity);
        location=findViewById(R.id.location2);
        location.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://maps.app.goo.gl/9x83MCjx7mbtr5e69"));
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
                intent.setData(Uri.parse("https://www.googleadservices.com/pagead/aclk?sa=L&ai=DChcSEwi_39H77eSMAxWvIIMDHYU7HS4YABAAGgJzZg&co=1&gclid=CjwKCAjwk43ABhBIEiwAvvMEB_8zlO5nMA4Nw1nhRAl6CgyD-MtBHS09ZI_Rov5crXSzgZPu3IfRTxoCkJQQAvD_BwE&ohost=www.google.com&cid=CAESVuD2nkVIv4EWbXBfSlc32rBulhUvfg2M1s4GB_DlQkRTp24AqkfCpuLSQGSlsuc3uXVzZZAcsJAjK0NwwW9HzcyNtBOgRvF8OYOTFxhqQlwUjZIOuRpt&sig=AOD64_2LljtbnvoNWXvcJRUkaAiWr241NQ&q&adurl&ved=2ahUKEwiTrcv77eSMAxVvUGcHHXxZPc4Q0Qx6BAgUEAE"));
                startActivity(intent);
            }
        });
        wikipedia=findViewById(R.id.wikipedia2);
        wikipedia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://en.wikipedia.org/wiki/Ramoji_Film_City"));
                startActivity(intent);
            }
        });
        hotels=findViewById(R.id.hotellayout1);
        hotels.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://maps.app.goo.gl/bEnffymjAvEk1EBv5"));
                startActivity(intent);
            }
        });
        backbutton=findViewById(R.id.imageView7);
        backbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view)
            {
                Intent intent = new Intent(ramojifilmcity.this, hyderabad.class);
                startActivity(intent);
            }
        });
    }
}