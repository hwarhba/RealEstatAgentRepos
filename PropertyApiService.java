package com.example.realestateagent;

import java.util.List;
import java.util.Map;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;

public interface PropertyApiService {

    // Maps to: POST /api/properties
    @POST("api/properties")
    Call<Property> createProperty(@Body Property property);

    // Maps to: GET /api/properties
    @GET("api/properties")
    Call<List<Property>> getAllProperties();

    // Maps to: GET /api/properties/search?city=Jerusalem&rooms=2
    @GET("api/properties/search")
    Call<List<Property>> searchProperties(@QueryMap Map<String, String> filters);
}
