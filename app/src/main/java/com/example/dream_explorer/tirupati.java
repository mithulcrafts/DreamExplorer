package com.example.dream_explorer;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;
import android.widget.ImageView;

public class tirupati extends AppCompatActivity {

    MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tirupati);


        mediaPlayer = MediaPlayer.create(this, R.raw.venkatesayamusic);
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(true);
            mediaPlayer.start();
        }
        // Views and click listeners
        ImageView img1 = findViewById(R.id.imageView3);
        ImageView img2 = findViewById(R.id.imageView4);
        TextView txt1 = findViewById(R.id.textView4);
        TextView txt2 = findViewById(R.id.textView5);

        img1.setOnClickListener(v -> startActivity(new Intent(tirupati.this, tirupatimaintemple.class)));
        txt1.setOnClickListener(v -> startActivity(new Intent(tirupati.this, tirupatimaintemple.class)));
        img2.setOnClickListener(v -> startActivity(new Intent(tirupati.this, place1.class)));
        txt2.setOnClickListener(v -> startActivity(new Intent(tirupati.this, place1.class)));
        ImageView backbutton;
        backbutton=findViewById(R.id.imageView12);
        backbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view)
            {
                Intent intent = new Intent(tirupati.this, Dashboard.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

}
