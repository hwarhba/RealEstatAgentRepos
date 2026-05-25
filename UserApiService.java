package com.example.realestateagent;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface UserApiService {

    // Maps to: POST /api/users
    @POST("api/users")
    Call<User> createUser(@Body User user);

    // Maps to: GET /api/users/:uid
    @GET("api/users/{uid}")
    Call<User> getUserByFirebaseUid(@Path("uid") String firebaseUid);

    // Maps to: PUT /api/users/:uid
    @PUT("api/users/{uid}")
    Call<User> updateUser(@Path("uid") String firebaseUid, @Body User user);
}
