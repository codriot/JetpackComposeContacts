package com.example.jetpackcomposecontacts.data.remote.dto

import com.google.gson.annotations.SerializedName

data class UserResponseSuccessDto(
    val success: Boolean,
    val messages: List<String>?,
    val data: UserResponse?,
    val status: Int
)

data class UserResponse(
    val id: String?,
    val createdAt: String?,
    val firstName: String?,
    val lastName: String?,
    val phoneNumber: String?,
    val profileImageUrl: String?
)
