package com.example.weatherapp.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.weatherapp.models.City;
import com.example.weatherapp.repository.FirestoreRepository;
import com.example.weatherapp.repository.WeatherRepository;
import com.google.firebase.auth.FirebaseAuth;
import java.util.List;

public class SearchViewModel extends ViewModel {
    private final WeatherRepository weatherRepo;
    private final FirestoreRepository firestoreRepo;
    private final MutableLiveData<List<City>> searchResults = new MutableLiveData<>();
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();
    private final MutableLiveData<String> successMessage = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>(false);
    private final String uid;

    public SearchViewModel() {
        weatherRepo = new WeatherRepository();
        firestoreRepo = new FirestoreRepository();
        uid = FirebaseAuth.getInstance().getCurrentUser() != null ? FirebaseAuth.getInstance().getCurrentUser().getUid()
                : null;
    }

    public LiveData<List<City>> getSearchResults() {
        return searchResults;
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    public LiveData<String> getSuccessMessage() {
        return successMessage;
    }

    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    public void searchCity(String query) {
        isLoading.setValue(true);
        weatherRepo.searchCity(query, new WeatherRepository.SearchCallback() {
            @Override
            public void onSuccess(List<City> cities) {
                isLoading.postValue(false);
                searchResults.postValue(cities);
            }

            @Override
            public void onError(String message) {
                isLoading.postValue(false);
                errorMessage.postValue(message);
            }
        });
    }

    public void addFavorite(City city) {
        if (uid == null)
            return;
        firestoreRepo.addFavorite(city, uid, new FirestoreRepository.FirestoreCallback() {
            @Override
            public void onSuccess() {
                successMessage.postValue("Added to favorites");
            }

            @Override
            public void onError(String message) {
                errorMessage.postValue("Error adding favorite: " + message);
            }
        });
    }
}
