package com.example.dream_explorer;

import android.content.Intent;
import android.media.Image;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class Dashboard extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        EditText editText = findViewById(R.id.editTextText);
        LinearLayout searchIcon = findViewById(R.id.searchBar);
        LinearLayout l1 = findViewById(R.id.ll1);
        LinearLayout l2 = findViewById(R.id.ll2);
        LinearLayout l3 = findViewById(R.id.ll3);
        LinearLayout l4  = findViewById(R.id.ll4);
        Button B=findViewById(R.id.button2);
        ImageView i=findViewById(R.id.imageView2);

        searchIcon.setOnClickListener(v -> {
            String input = editText.getText().toString().trim().toLowerCase();

            switch (input) {
                case "shimla":
                    startActivity(new Intent(this, shimla.class));
                    break;
                case "leh":
                    startActivity(new Intent(this, lah.class));
                    break;
                case "west gujarat":
                    startActivity(new Intent(this, westgujarat.class));
                    break;
                case "gwalior":
                    startActivity(new Intent(this, gwalior.class));
                    break;
                case "delhi":
                    startActivity(new Intent(this, delhi.class));
                    break;
                case "agra":
                    startActivity(new Intent(this, agra.class));
                    break;
                case "mumbai":
                    startActivity(new Intent(this, mumbai.class));
                    break;
                case "goa":
                    startActivity(new Intent(this, goa.class));
                    break;
                case "hyderabad":
                    startActivity(new Intent(this, hyderabad.class));
                    break;
                case "tirupati":
                    startActivity(new Intent(this, tirupati.class));
                    break;
                case "dwarka":
                    startActivity(new Intent(this, dwarka.class));
                    break;
                case "somnath":
                    startActivity(new Intent(this, somnath.class));
                    break;
                default:
                    Toast.makeText(this, "City not found", Toast.LENGTH_SHORT).show();
                    break;
            }
        });


        l1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // This opens the devotional places dashboard
                Intent intent = new Intent(Dashboard.this, fcity.class);
                startActivity(intent);
            }
        });
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // This opens the devotional places dashboard
                Intent intent = new Intent(Dashboard.this, devotionalplaces.class);
                startActivity(intent);
            }
        });
        l3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // This opens the devotional places dashboard
                Intent intent = new Intent(Dashboard.this, hillstation.class);
                startActivity(intent);
            }
        });
        l4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // This opens the devotional places dashboard
                Intent intent = new Intent(Dashboard.this, wildlife.class);
                startActivity(intent);
            }
        });
        B.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // This opens the devotional places dashboard
                Intent intent = new Intent(Dashboard.this, explore.class);
                startActivity(intent);
            }
        });
        i.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // This opens the devotional places dashboard
                Intent intent = new Intent(Dashboard.this, explore.class);
                startActivity(intent);
            }
        });
    }
}
