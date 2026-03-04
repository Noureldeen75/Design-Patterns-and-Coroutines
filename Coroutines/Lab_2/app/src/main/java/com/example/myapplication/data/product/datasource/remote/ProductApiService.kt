package com.example.myapplication.data.product.datasource.remote

import com.example.myapplication.data.product.model.ProductListResponse
import retrofit2.Response
import retrofit2.http.GET

interface ProductApiService {
    @GET("products")
    suspend fun fetchAllProducts(): Response<ProductListResponse>
}
