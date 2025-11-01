package com.example.repositivapdm;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface ApiResponse {
    @GET("api/facts/random")
    Call<Fact> getRandomFact();

    @GET("api/facts/{id}")
    Call<Fact> getFact(@Path("id") String id);

}
