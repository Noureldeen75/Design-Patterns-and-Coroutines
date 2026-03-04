package com.example.myapplication.data.product.repo

import com.example.myapplication.data.product.datasource.local.ProductLocalDataSource
import com.example.myapplication.data.product.datasource.remote.ProductRemoteDataSource
import com.example.myapplication.data.product.model.Product
import kotlinx.coroutines.flow.Flow

class ProductRepository(
    private val remoteDataSource: ProductRemoteDataSource,
    private val localDataSource: ProductLocalDataSource
) {

    fun getAllProducts(): Flow<List<Product>> = localDataSource.getAllProducts()

    suspend fun refreshProducts() {
        val products = remoteDataSource.getAllProducts()
        localDataSource.insertProducts(products)
    }
}
