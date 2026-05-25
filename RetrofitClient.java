package com.example.realestateagent;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {
    private static final String BASE_URL = "http://10.0.2"; // Local emulator address
    private static Retrofit retrofit = null;

    private static Retrofit getClient() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }

    public static UserApiService getUserApi() {
        return getClient().create(UserApiService.class);
    }

    public static PropertyApiService getPropertyApi() {
        return getClient().create(PropertyApiService.class);
    }
}
