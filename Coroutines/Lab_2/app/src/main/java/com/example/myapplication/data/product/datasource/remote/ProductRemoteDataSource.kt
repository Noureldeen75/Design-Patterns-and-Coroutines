package com.example.myapplication.data.product.datasource.remote

import com.example.myapplication.data.network.Network
import com.example.myapplication.data.product.model.Product

class ProductRemoteDataSource {
    private val apiService = Network.productApiService

    suspend fun getAllProducts(): List<Product> {
        val response = apiService.fetchAllProducts()
        if (response.isSuccessful) {
            return response.body()?.products ?: emptyList()
        } else {
            throw Exception("Failed to fetch products: ${response.message()}")
        }
    }
}
