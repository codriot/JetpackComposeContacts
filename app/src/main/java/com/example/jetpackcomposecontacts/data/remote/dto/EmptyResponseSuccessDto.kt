package com.example.jetpackcomposecontacts.data.remote.dto

data class EmptyResponseSuccessDto(
    val success: Boolean,
    val messages: List<String>?,
    val data: Any?,
    val status: Int
)
