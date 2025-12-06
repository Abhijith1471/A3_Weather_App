package com.example.weatherapp.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.weatherapp.databinding.ItemCityBinding;
import com.example.weatherapp.models.City;
import java.util.List;

public class CityAdapter extends RecyclerView.Adapter<CityAdapter.CityViewHolder> {

    private List<City> cities;
    private final OnItemClickListener itemClickListener;
    private final OnActionClickListener actionClickListener;
    private final boolean isFavoriteList;

    public interface OnItemClickListener {
        void onItemClick(City city);
    }

    public interface OnActionClickListener {
        void onActionClick(City city);
    }

    public CityAdapter(List<City> cities, boolean isFavoriteList, OnItemClickListener itemListener,
            OnActionClickListener actionListener) {
        this.cities = cities;
        this.isFavoriteList = isFavoriteList;
        this.itemClickListener = itemListener;
        this.actionClickListener = actionListener;
    }

    public void setCities(List<City> cities) {
        this.cities = cities;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CityViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCityBinding binding = ItemCityBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new CityViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull CityViewHolder holder, int position) {
        City city = cities.get(position);
        holder.bind(city);
    }

    @Override
    public int getItemCount() {
        return cities.size();
    }

    class CityViewHolder extends RecyclerView.ViewHolder {
        private final ItemCityBinding binding;

        public CityViewHolder(ItemCityBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(City city) {
            binding.tvCityName.setText(city.getName());
            binding.tvRegionCountry.setText(city.getRegion() + ", " + city.getCountry());

            if (isFavoriteList) {
                binding.btnAction.setImageResource(android.R.drawable.ic_menu_delete);
            } else {
                binding.btnAction.setImageResource(android.R.drawable.ic_menu_add);
            }

            binding.getRoot().setOnClickListener(v -> itemClickListener.onItemClick(city));
            binding.btnAction.setOnClickListener(v -> actionClickListener.onActionClick(city));
        }
    }
}
