package com.example.devarakaadu

data class Report(
    val id: Int,
    val message: String,
    val timestamp: Long = System.currentTimeMillis()
)