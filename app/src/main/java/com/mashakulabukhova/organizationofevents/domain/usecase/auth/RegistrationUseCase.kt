package com.mashakulabukhova.organizationofevents.domain.usecase.auth

import com.mashakulabukhova.organizationofevents.domain.entities.User
import com.mashakulabukhova.organizationofevents.domain.repository.AuthRepository

class RegistrationUseCase(
    private val authRepository: AuthRepository
) {

    suspend fun registration(): User {
        return authRepository.registration()
    }
}