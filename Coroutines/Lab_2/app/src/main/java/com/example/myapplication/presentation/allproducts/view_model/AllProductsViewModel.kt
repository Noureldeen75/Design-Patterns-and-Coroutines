package com.example.myapplication.presentation.allproducts.view_model

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.ConnectivityHelper
import com.example.myapplication.data.db.AppDatabase
import com.example.myapplication.data.product.datasource.local.ProductLocalDataSource
import com.example.myapplication.data.product.datasource.remote.ProductRemoteDataSource
import com.example.myapplication.data.product.model.Product
import com.example.myapplication.data.product.repo.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AllProductsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ProductRepository

    private val _products: StateFlow<List<Product>>
    val products: StateFlow<List<Product>> get() = _products

    private val _loading = MutableStateFlow(true)
    val loading: StateFlow<Boolean> get() = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> get() = _error

    init {
        val database = AppDatabase.getDatabase(application)
        val localDataSource = ProductLocalDataSource(database.productDao())
        val remoteDataSource = ProductRemoteDataSource()
        repository = ProductRepository(remoteDataSource, localDataSource)

        _products = repository.getAllProducts()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )

        refreshProducts()
    }

    fun refreshProducts() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            try {
                if (ConnectivityHelper.hasNetworkConnection(getApplication())) {
                    repository.refreshProducts()
                }
            } catch (e: Exception) {
                _error.value = e.message ?: "Failed to load products"
            } finally {
                _loading.value = false
            }
        }
    }
}
