package com.rockers.celestique.data.remote

import com.rockers.celestique.data.model.RegisterRequest
import com.rockers.celestique.data.model.LoginRequest

import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.Response

interface AuthApi {

    @POST("api/register")
    suspend fun register(
        @Body request: RegisterRequest
    ): Response<String>   // ✅ MUST BE Response<String>

    @POST("api/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<String>   // ✅ MUST BE Response<String>
}
