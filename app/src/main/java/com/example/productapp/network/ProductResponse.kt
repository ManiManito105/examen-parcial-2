package com.example.productapp.network

import com.example.productapp.data.model.Product

data class ProductResponse(
    val success: Boolean,
    val message: String,
    val httpCode: String,
    val data: List<Product>
)
