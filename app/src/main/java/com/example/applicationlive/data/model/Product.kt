package com.example.applicationlive.data.model

import com.google.gson.annotations.SerializedName

data class Product(
    @SerializedName("id")
    val id: Int,
    @SerializedName("title")
    val title: String,
    @SerializedName("price")
    val price: Double,
    @SerializedName("discountPercentage")
    val discount: Double,
    @SerializedName("rating")
    val rating: Double,
    @SerializedName("thumbnail")
    val thumbnail: String
)
