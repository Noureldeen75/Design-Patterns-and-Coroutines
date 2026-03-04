package com.example.myapplication

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import com.example.myapplication.data.db.AppDatabase
import com.example.myapplication.data.network.Network

class ProductSyncWorker(context: Context, workerParams: WorkerParameters) : CoroutineWorker(context, workerParams) {
    override suspend fun doWork(): Result {
        return try {
            val database = AppDatabase.getDatabase(applicationContext)

            if (ConnectivityHelper.hasNetworkConnection(applicationContext)) {
                val apiService = Network.productApiService
                val response = apiService.fetchAllProducts()

                if (response.isSuccessful) {
                    val fetchedProducts = response.body()?.products

                    if (fetchedProducts != null) {
                        database.productDao().insertProducts(fetchedProducts)
                    } else {
                        return Result.failure(workDataOf("errMsg" to "Null products"))
                    }

                    Result.success()
                } else {
                    Result.failure(workDataOf("errMsg" to "Failed to load products"))
                }
            } else {
                Result.success()
            }
        } catch (e: Exception) {
            Result.failure(workDataOf("errMsg" to e.toString()))
        }
    }
}
