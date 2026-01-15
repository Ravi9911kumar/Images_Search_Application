package com.example.imagesearch_app.model

import android.util.Log


class ModelRepoImplementation {
    private val apiservice by lazy { RetrofitInstance.getResponse() }
    suspend fun getResponse(q: String): Result<List<Hit>> {
        return try {
            val response = apiservice.GetApiService(q = q)
            Log.d("PIXABAY", "Hits size: ${response.hits.size}")
            Result.success(response.hits)

        } catch (
            e: Exception
        ) {
            Result.failure(e)

        }
    }
}