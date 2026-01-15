package com.example.imagesearch_app.model

data class ApiResponseModel(
    val hits: List<Hit>,
    val total: Int?=null,
    val totalHits: Int?=null
)