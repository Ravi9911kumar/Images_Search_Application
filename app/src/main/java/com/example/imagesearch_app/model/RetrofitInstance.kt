package com.example.imagesearch_app.model

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// https://pixabay.com/api/?key=40308333-07c19e899666cb68334ed3a46&q=yellow

object RetrofitInstance {
   private fun RetrofitInstance(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://pixabay.com/")
            .addConverterFactory(GsonConverterFactory
                .create()
            ).build()
    }
    fun getResponse(): ApiService{
        return RetrofitInstance().create(ApiService::class.java)

    }


}