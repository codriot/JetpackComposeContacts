package com.example.jetpackcomposecontacts.data.remote

import com.example.jetpackcomposecontacts.data.remote.dto.*
import retrofit2.http.*
import okhttp3.MultipartBody

interface ApiService {
    @POST("/api/User")
    suspend fun createUser(
        @Body body: CreateUserRequest
    ): UserResponseSuccessDto

    @GET("/api/User/{id}")
    suspend fun getUser(
        @Path("id") id: String
    ): UserResponseSuccessDto

    @PUT("/api/User/{id}")
    suspend fun updateUser(
        @Path("id") id: String,
        @Body body: UpdateUserRequest
    ): UserResponseSuccessDto

    @DELETE("/api/User/{id}")
    suspend fun deleteUser(
        @Path("id") id: String
    ): EmptyResponseSuccessDto

    @GET("/api/User/GetAll")
    suspend fun getAllUsers(): UserListResponseSuccessDto

    @Multipart
    @POST("/api/User/UploadImage")
    suspend fun uploadImage(
        @Part image: MultipartBody.Part
    ): UploadImageResponseSuccessDto
}
