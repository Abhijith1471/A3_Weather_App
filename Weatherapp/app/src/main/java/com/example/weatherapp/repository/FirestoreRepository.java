package com.example.weatherapp.repository;

import com.example.weatherapp.models.City;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FirestoreRepository {

    private final FirebaseFirestore db = FirebaseFirestore.getInstance();
    private static final String COLLECTION_USERS = "users";
    private static final String COLLECTION_FAVORITES = "favorites";

    public interface FirestoreCallback {
        void onSuccess();

        void onError(String message);
    }

    public interface GetFavoritesCallback {
        void onSuccess(List<City> cities);

        void onError(String message);
    }

    public void addFavorite(City city, String uid, FirestoreCallback callback) {
        Map<String, Object> cityMap = new HashMap<>();
        cityMap.put("name", city.getName());
        cityMap.put("region", city.getRegion());
        cityMap.put("country", city.getCountry());
        cityMap.put("lat", city.getLat());
        cityMap.put("lon", city.getLon());

        db.collection(COLLECTION_USERS).document(uid)
                .collection(COLLECTION_FAVORITES).document(city.getName())
                .set(cityMap)
                .addOnSuccessListener(aVoid -> callback.onSuccess())
                .addOnFailureListener(e -> callback.onError(e.getMessage()));
    }

    public void removeFavorite(String cityName, String uid, FirestoreCallback callback) {
        db.collection(COLLECTION_USERS).document(uid)
                .collection(COLLECTION_FAVORITES).document(cityName)
                .delete()
                .addOnSuccessListener(aVoid -> callback.onSuccess())
                .addOnFailureListener(e -> callback.onError(e.getMessage()));
    }

    public void getFavorites(String uid, GetFavoritesCallback callback) {
        db.collection(COLLECTION_USERS).document(uid)
                .collection(COLLECTION_FAVORITES)
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    List<City> cities = new ArrayList<>();
                    for (QueryDocumentSnapshot document : queryDocumentSnapshots) {
                        City city = document.toObject(City.class);
                        cities.add(city);
                    }
                    callback.onSuccess(cities);
                })
                .addOnFailureListener(e -> callback.onError(e.getMessage()));
    }
}
