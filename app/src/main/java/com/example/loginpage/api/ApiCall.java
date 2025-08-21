package com.example.loginpage.api;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface ApiCall {
@GET("api")
Call<ResponseBody> getUsers(@Query("results") String result);
}
