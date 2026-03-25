package com.example.bookfinder

data class Book(
    val title: String,
    val author: String,
    val imageUrl: String,
    val description: String = "",
    var isFavorite: Boolean = false
)