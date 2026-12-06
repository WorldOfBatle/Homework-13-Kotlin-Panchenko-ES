package com.example.homework13

data class Book(
    val title: String,
    val author: String,
    val coverResId: Int,
    val description: String = "",
    var isFavorite: Boolean = false
)