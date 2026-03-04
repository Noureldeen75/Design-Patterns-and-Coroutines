package com.example.myapplication.data.network

import com.example.myapplication.data.product.datasource.remote.ProductApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object Network {
    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://dummyjson.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val productApiService: ProductApiService = retrofit.create(ProductApiService::class.java)
}
