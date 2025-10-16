package com.example.jetpackcomposecontacts.domain.repository

import com.example.jetpackcomposecontacts.data.remote.dto.*
import okhttp3.MultipartBody

interface UserRepository {
    suspend fun createUser(request: CreateUserRequest): UserResponseSuccessDto
    suspend fun getUser(id: String): UserResponseSuccessDto
    suspend fun updateUser(id: String, request: UpdateUserRequest): UserResponseSuccessDto
    suspend fun deleteUser(id: String): EmptyResponseSuccessDto
    suspend fun getAllUsers(): UserListResponseSuccessDto
    suspend fun uploadImage(image: MultipartBody.Part): UploadImageResponseSuccessDto
}
