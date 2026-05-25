package com.example.myorders

data class OrderModel(
    val id: String,
    val title: String,
    val dateTime: String,
    val pickup: String,
    val drop: String,
    val price: String,
    val status: String
)
