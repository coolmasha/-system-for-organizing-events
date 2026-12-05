package com.mashakulabukhova.organizationofevents.domain.usecase.auth

import com.mashakulabukhova.organizationofevents.domain.entities.User
import com.mashakulabukhova.organizationofevents.domain.repository.AuthRepository

class LogoutUseCase(
    private val authRepository: AuthRepository
) {

    suspend fun logout() {
        return authRepository.logout()
    }

}