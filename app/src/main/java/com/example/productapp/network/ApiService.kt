package com.example.productapp.network

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @GET("products")
    fun getProducts(): Call<ProductResponse>

    @POST("products")
    fun addProduct(@Body productRequest: ProductRequest): Call<RegisterResponse>

}