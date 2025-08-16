package com.example.dream_explorer;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.net.Uri;
import android.content.Intent;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

public class kutch extends AppCompatActivity {

    ImageView location,saved,unsaved,wikipedia;
    TextView clickhere;
    LinearLayout hotels;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kutch);
        location=findViewById(R.id.location2);
        location.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://maps.app.goo.gl/heUEBxd5wCEveihu6"));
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
                intent.setData(Uri.parse("https://www.rannutsav.com/"));
                startActivity(intent);
            }
        });
        wikipedia=findViewById(R.id.wikipedia2);
        wikipedia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://en.wikipedia.org/wiki/Great_Rann_of_Kutch"));
                startActivity(intent);
            }
        });
        hotels=findViewById(R.id.hotellayout1);
        hotels.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://www.google.com/maps/search/hotel+near+,Kachchh+ranuttasav/@23.4985118,69.5368186,10z/data=!3m1!4b1?entry=ttu&g_ep=EgoyMDI1MDQwOS4wIKXMDSoASAFQAw%3D%3D"));
                startActivity(intent);
            }
        });
    }
}