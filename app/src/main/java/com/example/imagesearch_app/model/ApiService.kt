package com.example.imagesearch_app.model

import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("api/")
    suspend fun GetApiService(
        @Query("key") key: String = "40308333-07c19e899666cb68334ed3a46",
        @Query("q") q: String,
    ):ApiResponseModel


}