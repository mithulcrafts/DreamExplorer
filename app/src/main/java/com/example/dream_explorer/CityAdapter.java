package com.example.dream_explorer;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CityAdapter extends RecyclerView.Adapter<CityAdapter.ViewHolder> {
    private List<City> cities;

    public CityAdapter(List<City> cities) {
        this.cities = cities;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public TextView textView;
        public ImageView imageView;
        public CardView cardView;

        public ViewHolder(View view) {
            super(view);
            textView = view.findViewById(R.id.text_view);
            imageView = view.findViewById(R.id.image_view);
            cardView = view.findViewById(R.id.card_view);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.layout_text_image, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        City city = cities.get(position);
        holder.textView.setText(city.getName());
        holder.imageView.setImageResource(city.getImageResId());

        // Add click listener to the CardView
        holder.cardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent;
                switch (city.getName()) {
                    case "Agra":
                        intent = new Intent(v.getContext(), agra.class);
                        break;
                    case "Delhi":
                        intent = new Intent(v.getContext(), delhi.class);
                        break;
                    case "Gwalior":
                        intent = new Intent(v.getContext(), gwalior.class);
                        break;
                    case "Hyderabad":
                        intent = new Intent(v.getContext(), hyderabad.class);
                        break;
                    case "Lah":
                        intent = new Intent(v.getContext(), lah.class);
                        break;
                    case "Dwarka":
                        intent = new Intent(v.getContext(), dwarka.class);
                        break;
                    case "Goa":
                        intent = new Intent(v.getContext(), goa.class);
                        break;
                    case "Somnath":
                        intent = new Intent(v.getContext(), somnath.class);
                        break;
                    case "Tirupati":
                        intent = new Intent(v.getContext(), tirupati.class);
                        break;
                    case "Shimla":
                        intent = new Intent(v.getContext(), shimla.class);
                        break;
                    case "Mumbai":
                        intent = new Intent(v.getContext(), mumbai.class);
                        break;
                    default:
                        return; // No activity for unknown city
                }
                intent.putExtra("city_name", city.getName());
                intent.putExtra("city_image", city.getImageResId());
                v.getContext().startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return cities.size();
    }
}