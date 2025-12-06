package com.example.weatherapp.repository;

import android.util.Log;
import androidx.annotation.NonNull;
import com.example.weatherapp.models.WeatherData;
import com.example.weatherapp.models.City;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONObject;
import org.json.JSONArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class WeatherRepository {
    private static final String TAG = "WxRepository";
    private static final String API_TOKEN = "a0e6dc8843f04e05a1c184423250811";
    private static final String BASE_ENDPOINT = "https://api.weatherapi.com/v1/current.json";
    private static final String SEARCH_ENDPOINT = "https://api.weatherapi.com/v1/search.json";

    private final OkHttpClient httpClient = new OkHttpClient();
    private final Executor backgroundExecutor = Executors.newSingleThreadExecutor();

    public interface WeatherCallback {
        void onSuccess(WeatherData data);

        void onError(String message);
    }

    public interface SearchCallback {
        void onSuccess(List<City> cities);

        void onError(String message);
    }

    public void fetchWeather(String location, WeatherCallback callback) {
        String url = BASE_ENDPOINT + "?key=" + API_TOKEN + "&q=" + location;
        Request request = new Request.Builder().url(url).build();

        httpClient.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.e(TAG, "network failure", e);
                callback.onError("Network error: " + e.getMessage());
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                if (!response.isSuccessful()) {
                    callback.onError("Server returned: " + response.code());
                    return;
                }
                String body = response.body().string();
                try {
                    JSONObject root = new JSONObject(body);
                    JSONObject locationObj = root.getJSONObject("location");
                    JSONObject current = root.getJSONObject("current");
                    String name = locationObj.getString("name");
                    double tempC = current.getDouble("temp_c");
                    double tempF = current.getDouble("temp_f");
                    double feelsC = current.getDouble("feelslike_c");
                    double feelsF = current.getDouble("feelslike_f");
                    String condition = current.getJSONObject("condition").getString("text");
                    int humidity = current.getInt("humidity");
                    double windKph = current.getDouble("wind_kph");
                    double uv = current.getDouble("uv");

                    WeatherData data = new WeatherData(name, tempC, tempF, condition, feelsC, feelsF, humidity, windKph,
                            uv);
                    callback.onSuccess(data);
                } catch (Exception e) {
                    Log.e(TAG, "parsing failure", e);
                    callback.onError("Parsing error: " + e.getMessage());
                }
            }
        });
    }

    public void searchCity(String query, SearchCallback callback) {
        String url = SEARCH_ENDPOINT + "?key=" + API_TOKEN + "&q=" + query;
        Request request = new Request.Builder().url(url).build();

        httpClient.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.e(TAG, "search network failure", e);
                callback.onError("Network error: " + e.getMessage());
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                if (!response.isSuccessful()) {
                    callback.onError("Server returned: " + response.code());
                    return;
                }
                String body = response.body().string();
                try {
                    JSONArray root = new JSONArray(body);
                    List<City> cities = new ArrayList<>();
                    for (int i = 0; i < root.length(); i++) {
                        JSONObject obj = root.getJSONObject(i);
                        String name = obj.getString("name");
                        String region = obj.getString("region");
                        String country = obj.getString("country");
                        double lat = obj.getDouble("lat");
                        double lon = obj.getDouble("lon");
                        cities.add(new City(name, region, country, lat, lon));
                    }
                    callback.onSuccess(cities);
                } catch (Exception e) {
                    Log.e(TAG, "search parsing failure", e);
                    callback.onError("Parsing error: " + e.getMessage());
                }
            }
        });
    }
}
