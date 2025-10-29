package com.example.productapp.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize


@Parcelize
data class Product(
    val id: Int = 0,
    val name: String,
    val price: Double,
    val description: String
) : Parcelable
