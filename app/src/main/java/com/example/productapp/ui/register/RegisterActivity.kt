package com.example.productapp.ui.register

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.viewModels
import androidx.databinding.DataBindingUtil
import com.example.productapp.R
import com.example.productapp.data.repository.ProductRepository
import com.example.productapp.databinding.ActivityRegisterBinding
import com.example.productapp.network.ApiClient
import com.example.productapp.network.ProductRequest
import com.example.productapp.ui.listproducts.ListProductActivity

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private val viewModel: RegisterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSave.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            val price = binding.etPrice.text.toString().trim()
            val description = binding.etDescription.text.toString().trim()

            if (name.isEmpty() || price.isEmpty() || description.isEmpty()) {
                Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            viewModel.saveProduct(name, price, description)
        }

        viewModel.productSaved.observe(this) { message ->
            message?.let {
                Toast.makeText(this, it, Toast.LENGTH_LONG).show()
                startActivity(Intent(this, ListProductActivity::class.java))
                finish()
            }
        }
    }
}

