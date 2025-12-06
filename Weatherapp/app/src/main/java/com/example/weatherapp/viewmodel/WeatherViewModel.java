package com.example.weatherapp.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.weatherapp.models.WeatherData;
import com.example.weatherapp.repository.WeatherRepository;

public class WeatherViewModel extends ViewModel {
    private WeatherRepository weatherRepo;
    private MutableLiveData<WeatherData> currentWeather = new MutableLiveData<>();
    private MutableLiveData<Boolean> isLoading = new MutableLiveData<>(false);
    private MutableLiveData<String> errorMessage = new MutableLiveData<>();

    public WeatherViewModel() {
        weatherRepo = new WeatherRepository();
    }

    public LiveData<WeatherData> getCurrentWeather() { return currentWeather; }
    public LiveData<Boolean> getIsLoading() { return isLoading; }
    public LiveData<String> getErrorMessage() { return errorMessage; }

    public void loadWeather(String location) {
        isLoading.postValue(true);
        errorMessage.postValue(null);
        weatherRepo.fetchWeather(location, new WeatherRepository.WeatherCallback() {
            @Override public void onSuccess(WeatherData data) {
                isLoading.postValue(false);
                currentWeather.postValue(data);
            }
            @Override public void onError(String message) {
                isLoading.postValue(false);
                errorMessage.postValue(message);
            }
        });
    }
}
