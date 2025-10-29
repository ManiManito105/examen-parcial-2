package com.example.productapp.ui.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.MutableLiveData
import com.example.productapp.network.ProductRequest
import com.example.productapp.data.repository.ProductRepository

class RegisterViewModel : ViewModel() {

    val productSaved = MutableLiveData<String?>()

    private val repository = ProductRepository()

    fun saveProduct(name: String, price: String, description: String) {
        val request = ProductRequest(name, price, description)

        repository.addProduct(
            productRequest = request,
            onSuccess = { response ->
                productSaved.value = response.message
            },
            onError = { error ->
                productSaved.value = error
            }
        )
    }
}
