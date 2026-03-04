package com.example.myapplication.data.product.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "products")
data class Product(
    @PrimaryKey val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val brand: String?,
    val thumbnail: String,
    val category: String,
    val rating: Double,
    val stock: Int
) : Serializable
