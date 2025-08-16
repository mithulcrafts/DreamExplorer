package com.example.dream_explorer;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

public class westgujarat extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_westgujarat);
        ImageView img1,img3,backbutton;
        img1=findViewById(R.id.imageView);
        img3=findViewById(R.id.imageView3);

        img1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(westgujarat.this, dwarka.class);
                startActivity(intent);
            }
        });



        img3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(westgujarat.this, somnath.class);
                startActivity(intent);
            }
        });
        backbutton=findViewById(R.id.imageView16);
        backbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view)
            {
                Intent intent = new Intent(westgujarat.this, Dashboard.class);
                startActivity(intent);
            }
        });
    }
}