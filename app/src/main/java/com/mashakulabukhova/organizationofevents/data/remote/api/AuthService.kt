package com.mashakulabukhova.organizationofevents.data.remote.api

import com.mashakulabukhova.organizationofevents.data.remote.LoginRequest
import com.mashakulabukhova.organizationofevents.data.remote.RegistrationRequest
import com.mashakulabukhova.organizationofevents.data.remote.AuthResponse
import com.mashakulabukhova.organizationofevents.data.remote.utils.NoAuth
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthService {

    @NoAuth
    @POST("/api/auth/login")
    suspend fun login(@Body body: LoginRequest): Response<AuthResponse>

    @NoAuth
    @POST("/api/auth/register")
    suspend fun register(@Body body: RegistrationRequest): Response<AuthResponse>
}