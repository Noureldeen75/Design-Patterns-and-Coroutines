package com.example.myapplication.data.product.datasource.local

import com.example.myapplication.data.product.model.Product
import kotlinx.coroutines.flow.Flow

class ProductLocalDataSource(private val productDao: ProductDao) {

    fun getAllProducts(): Flow<List<Product>> = productDao.getAllProducts()

    suspend fun insertProducts(products: List<Product>) {
        productDao.insertProducts(products)
    }
}
