package com.example.pr5_panarin.data

data class Product(
    val id: Int,
    val title: String,
    val article: String,
    val category: String,
    val price: Int,
    val seller: String,
    val rating: Double,
    val deliveryDays: Int,
    val description: String,
    val supportPhone: String
)
