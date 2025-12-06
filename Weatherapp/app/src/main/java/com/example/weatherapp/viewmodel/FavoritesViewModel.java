package com.example.weatherapp.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.weatherapp.models.City;
import com.example.weatherapp.repository.FirestoreRepository;
import com.google.firebase.auth.FirebaseAuth;
import java.util.List;

public class FavoritesViewModel extends ViewModel {
    private final FirestoreRepository firestoreRepo;
    private final MutableLiveData<List<City>> favorites = new MutableLiveData<>();
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>(false);
    private final String uid;

    public FavoritesViewModel() {
        firestoreRepo = new FirestoreRepository();
        uid = FirebaseAuth.getInstance().getCurrentUser() != null ? FirebaseAuth.getInstance().getCurrentUser().getUid()
                : null;
    }

    public LiveData<List<City>> getFavorites() {
        return favorites;
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    public void loadFavorites() {
        if (uid == null)
            return;
        isLoading.setValue(true);
        firestoreRepo.getFavorites(uid, new FirestoreRepository.GetFavoritesCallback() {
            @Override
            public void onSuccess(List<City> cities) {
                isLoading.setValue(false);
                favorites.setValue(cities);
            }

            @Override
            public void onError(String message) {
                isLoading.setValue(false);
                errorMessage.setValue(message);
            }
        });
    }

    public void removeFavorite(City city) {
        if (uid == null)
            return;
        firestoreRepo.removeFavorite(city.getName(), uid, new FirestoreRepository.FirestoreCallback() {
            @Override
            public void onSuccess() {
                loadFavorites();
            }

            @Override
            public void onError(String message) {
                errorMessage.setValue("Error removing favorite: " + message);
            }
        });
    }
}
