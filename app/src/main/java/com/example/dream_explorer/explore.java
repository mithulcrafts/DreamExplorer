package com.example.dream_explorer;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class explore extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explore);

        // Sample data: Replace with your city names and custom image resources
        List<City> cities = new ArrayList<>();
        cities.add(new City("Agra", R.drawable.tajmahal));
        cities.add(new City("Delhi", R.drawable.delhi));
        cities.add(new City("Gwalior", R.drawable.gwlfort));
        cities.add(new City("Hyderabad", R.drawable.hyderabad));
        cities.add(new City("Lah", R.drawable.lehpalace));
        cities.add(new City("Dwarka", R.drawable.dwarka));
        cities.add(new City("Goa", R.drawable.agondabeach));
        cities.add(new City("Somnath", R.drawable.somnath));
        cities.add(new City("Tirupati", R.drawable.tptyimage2));
        cities.add(new City("Shimla", R.drawable.green_valley));
        cities.add(new City("Mumbai", R.drawable.gatewayofindia));
        // Set up RecyclerView
        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new CityAdapter(cities));
    }
}