package com.example.jetpackcomposecontacts.data.repository

import com.example.jetpackcomposecontacts.data.remote.ApiClient
import com.example.jetpackcomposecontacts.data.remote.dto.*
import com.example.jetpackcomposecontacts.domain.repository.UserRepository
import okhttp3.MultipartBody

class UserRepositoryImpl : UserRepository {
    private val api = ApiClient.apiService

    override suspend fun createUser(request: CreateUserRequest): UserResponseSuccessDto {
        return api.createUser(request)
    }

    override suspend fun getUser(id: String): UserResponseSuccessDto {
        return api.getUser(id)
    }

    override suspend fun updateUser(id: String, request: UpdateUserRequest): UserResponseSuccessDto {
        return api.updateUser(id, request)
    }

    override suspend fun deleteUser(id: String): EmptyResponseSuccessDto {
        return api.deleteUser(id)
    }

    override suspend fun getAllUsers(): UserListResponseSuccessDto {
        return api.getAllUsers()
    }

    override suspend fun uploadImage(image: MultipartBody.Part): UploadImageResponseSuccessDto {
        return api.uploadImage(image)
    }
}
