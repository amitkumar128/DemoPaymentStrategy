package com.amit.recyclerviewpagination.data.remote

import com.amit.recyclerviewpagination.data.response.UserResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("users")
    suspend fun getUsers(
        @Query("page") page: Int
    ): UserResponse
}