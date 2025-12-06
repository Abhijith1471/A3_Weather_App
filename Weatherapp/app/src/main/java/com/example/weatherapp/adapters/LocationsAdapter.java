package com.example.weatherapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.weatherapp.R;
import java.util.List;

public class LocationsAdapter extends RecyclerView.Adapter<LocationsAdapter.LocationViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(String location);
    }

    private List<String> cityList;
    private OnItemClickListener itemClickListener;

    public LocationsAdapter(List<String> cityList, OnItemClickListener itemClickListener) {
        this.cityList = cityList;
        this.itemClickListener = itemClickListener;
    }

    @NonNull
    @Override
    public LocationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_location, parent, false);
        return new LocationViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull LocationViewHolder holder, int position) {
        final String city = cityList.get(position);
        holder.cityText.setText(city);
        holder.itemView.setOnClickListener(v -> {
            if (itemClickListener != null) itemClickListener.onItemClick(city);
        });
    }

    @Override
    public int getItemCount() { return cityList.size(); }

    static class LocationViewHolder extends RecyclerView.ViewHolder {
        TextView cityText;
        public LocationViewHolder(@NonNull View itemView) {
            super(itemView);
            cityText = itemView.findViewById(R.id.tvCityName);
        }
    }
}
