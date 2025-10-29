package com.example.productapp.data.repository

import com.example.productapp.data.model.Product
import com.example.productapp.network.ApiClient
import com.example.productapp.network.ProductRequest
import com.example.productapp.network.ProductResponse
import com.example.productapp.network.RegisterResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ProductRepository {

    fun getProducts(
        onSuccess: (List<Product>) -> Unit,
        onError: (String) -> Unit
    ) {
        val call = ApiClient.service.getProducts()

        call.enqueue(object : Callback<ProductResponse> {
            override fun onResponse(call: Call<ProductResponse>, response: Response<ProductResponse>) {
                if (response.isSuccessful && response.body()?.success == true) {
                    onSuccess(response.body()!!.data)
                } else {
                    val errorMessage = response.body()?.message ?: "Error al obtener productos"
                    onError(errorMessage)
                }
            }

            override fun onFailure(call: Call<ProductResponse>, t: Throwable) {
                onError("Error de red: ${t.message}")
            }
        })
    }

    fun addProduct(
        productRequest: ProductRequest,
        onSuccess: (RegisterResponse) -> Unit,
        onError: (String) -> Unit
    ) {
        val call = ApiClient.service.addProduct(productRequest)

        call.enqueue(object : Callback<RegisterResponse> {
            override fun onResponse(call: Call<RegisterResponse>, response: Response<RegisterResponse>) {
                if (response.isSuccessful && response.body()?.success == true) {
                    onSuccess(response.body()!!)
                } else {
                    val errorMessage = response.body()?.message ?: "Error al guardar producto"
                    onError(errorMessage)
                }
            }

            override fun onFailure(call: Call<RegisterResponse>, t: Throwable) {
                onError("Error de red: ${t.message}")
            }
        })
    }
}
