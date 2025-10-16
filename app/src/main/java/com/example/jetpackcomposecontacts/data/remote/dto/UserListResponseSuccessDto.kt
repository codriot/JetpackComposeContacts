package com.example.jetpackcomposecontacts.data.remote.dto

data class UserListResponseSuccessDto(
    val success: Boolean,
    val messages: List<String>?,
    val data: UserListResponse?,
    val status: Int
)

data class UserListResponse(
    val users: List<UserResponse>?
)
