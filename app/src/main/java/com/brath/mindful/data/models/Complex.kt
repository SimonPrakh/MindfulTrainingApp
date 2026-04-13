package com.brath.mindful.data.models

data class Complex(
    val id: String = "",
    val userId: String = "",
    val title: String = "",
    val sequenceIds: List<String> = emptyList()
)
