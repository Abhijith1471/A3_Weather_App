package com.example.weatherapp.ui;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.example.weatherapp.databinding.ActivityDetailsBinding;
import com.example.weatherapp.models.WeatherData;
import com.example.weatherapp.viewmodel.WeatherViewModel;

public class DetailsActivity extends AppCompatActivity {

    private ActivityDetailsBinding binding;
    private WeatherViewModel viewModel;
    private String cityName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDetailsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        cityName = getIntent().getStringExtra("location");
        if (cityName == null)
            cityName = "Toronto";

        binding.tvCityName.setText(cityName);

        viewModel = new ViewModelProvider(this).get(WeatherViewModel.class);

        viewModel.getIsLoading().observe(this, loading -> {
            binding.progressBar.setVisibility(loading ? View.VISIBLE : View.GONE);
        });
        viewModel.getCurrentWeather().observe(this, this::showWeather);
        viewModel.getErrorMessage().observe(this, err -> {
            if (err != null) {
                binding.tvError.setVisibility(View.VISIBLE);
                binding.tvError.setText(err);
            } else {
                binding.tvError.setVisibility(View.GONE);
            }
        });

        binding.btnBack.setOnClickListener(v -> finish());

       
        viewModel.loadWeather(cityName);
    }

    private void showWeather(WeatherData data) {
        if (data == null)
            return;
        binding.tvCityName.setText(data.getLocationName());
        binding.tvCondition.setText(data.getConditionDescription());
        binding.tvTemperature.setText(String.format("%.1f°C", data.getTemperatureCelsius()));
        binding.tvHumidity.setText(String.format("%d%%", data.getHumidity()));
        binding.tvWind.setText(String.format("%.1f kph", data.getWindKph()));
        binding.tvUv.setText(String.format("%.1f", data.getUv()));
    }
}
