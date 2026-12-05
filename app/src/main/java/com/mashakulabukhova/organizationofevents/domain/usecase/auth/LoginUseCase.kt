package com.mashakulabukhova.organizationofevents.domain.usecase.auth

import com.mashakulabukhova.organizationofevents.domain.entities.LoginData
import com.mashakulabukhova.organizationofevents.domain.entities.User
import com.mashakulabukhova.organizationofevents.domain.error.DomainError
import com.mashakulabukhova.organizationofevents.domain.repository.AuthRepository
import com.mashakulabukhova.organizationofevents.domain.utils.DomainResult
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {

    suspend operator fun invoke(loginData: LoginData): DomainResult<User> {
        if (loginData.password.length < 8) {
            return DomainResult.Error(DomainError.Auth.PasswordTooShort)
        }

        return authRepository.login(loginData)
    }
}