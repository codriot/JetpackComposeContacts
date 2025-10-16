package com.example.jetpackcomposecontacts.data.remote.dto

data class UploadImageResponseSuccessDto(
    val success: Boolean,
    val messages: List<String>?,
    val data: UploadImageResponse?,
    val status: Int
)

data class UploadImageResponse(
    val imageUrl: String?
)
