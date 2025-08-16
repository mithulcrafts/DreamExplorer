package com.example.dream_explorer;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class placedetailsactivity extends AppCompatActivity {

    ImageView imageView, location, saved, unsaved, wikipedia;
    TextView placeName, description, rating, budget, time, clickHere;
    LinearLayout hotelLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_placedetailsactivity);

        // Bind views
        imageView = findViewById(R.id.imageView);
        location = findViewById(R.id.location2);
        saved = findViewById(R.id.bookmarkicon2);
        unsaved = findViewById(R.id.bookmarkedicon2);
        wikipedia = findViewById(R.id.wikipedia2);
        placeName = findViewById(R.id.editTextText2);
        description = findViewById(R.id.textView3);
        rating = findViewById(R.id.rating1);
        time = findViewById(R.id.time1);
        budget = findViewById(R.id.textView8);
        clickHere = findViewById(R.id.clickhere2);
        hotelLayout = findViewById(R.id.hotellayout1);

        // Get data from Intent
        Intent intent = getIntent();
        String name = intent.getStringExtra("name");
        int imageResId = intent.getIntExtra("image", R.drawable.lgbg1);
        String descriptionText = intent.getStringExtra("description");
        String ratingText = intent.getStringExtra("rating");
        String budgetText = intent.getStringExtra("budget");
        String timeText = intent.getStringExtra("time");
        String mapUrl = intent.getStringExtra("mapUrl");
        String moreInfoUrl = intent.getStringExtra("moreInfoUrl");
        String wikiUrl = intent.getStringExtra("wikiUrl");
        String hotelsUrl = intent.getStringExtra("hotelsUrl");

        // Set values
        imageView.setImageResource(imageResId);
        placeName.setText(name);
        description.setText(descriptionText);
        rating.setText(ratingText);
        budget.setText(budgetText);
        time.setText(timeText);

        location.setOnClickListener(v -> openUrl(mapUrl));
        clickHere.setOnClickListener(v -> openUrl(moreInfoUrl));
        wikipedia.setOnClickListener(v -> openUrl(wikiUrl));
        hotelLayout.setOnClickListener(v -> openUrl(hotelsUrl));

        saved.setOnClickListener(v -> toggleBookmark(true));
        unsaved.setOnClickListener(v -> toggleBookmark(false));
    }

    private void toggleBookmark(boolean isSaved) {
        saved.setVisibility(isSaved ? View.GONE : View.VISIBLE);
        unsaved.setVisibility(isSaved ? View.VISIBLE : View.GONE);
    }

    private void openUrl(String url) {
        if (url != null && !url.isEmpty()) {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        }
    }
}
