package com.example.pr5_1

data class Specialty(
    val id: Int,
    val title: String,
    val description: String,
    val code: String,
    val duration: String,
    val qualification: String,

    val passingScore: Int,
    val budgetPlaces: Int,
    val educationForm: String
)