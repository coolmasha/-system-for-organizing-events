package com.mashakulabukhova.organizationofevents.data.remote.datasource

import com.mashakulabukhova.organizationofevents.data.remote.LoginRequest
import com.mashakulabukhova.organizationofevents.data.remote.RegistrationRequest
import com.mashakulabukhova.organizationofevents.data.remote.api.AuthService
import javax.inject.Inject


class AuthRemoteDataSource @Inject constructor(
    private val authService: AuthService
) {
    suspend fun login(body: LoginRequest) = authService.login(body = body)
    suspend fun register(body: RegistrationRequest) = authService.register(body = body)
}