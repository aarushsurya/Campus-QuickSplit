package com.example.campusquicksplit

data class Expense(
    val title: String,
    val amount: Double,
    val payer: String,
    val participants: List<String>,
    val category: String,
    val timestamp: Long = System.currentTimeMillis()
)