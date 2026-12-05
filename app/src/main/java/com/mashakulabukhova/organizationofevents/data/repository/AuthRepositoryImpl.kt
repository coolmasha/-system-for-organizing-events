package com.mashakulabukhova.organizationofevents.data.repository

import com.mashakulabukhova.organizationofevents.data.mapper.toRequest
import com.mashakulabukhova.organizationofevents.data.mapper.toUser
import com.mashakulabukhova.organizationofevents.data.remote.datasource.AuthRemoteDataSource
import com.mashakulabukhova.organizationofevents.data.remote.utils.BaseApiResponse
import com.mashakulabukhova.organizationofevents.data.remote.utils.NetworkResult
import com.mashakulabukhova.organizationofevents.domain.entities.LoginData
import com.mashakulabukhova.organizationofevents.domain.entities.RegistrationData
import com.mashakulabukhova.organizationofevents.domain.entities.User
import com.mashakulabukhova.organizationofevents.domain.error.DomainError
import com.mashakulabukhova.organizationofevents.domain.repository.AuthRepository
import com.mashakulabukhova.organizationofevents.domain.utils.DomainResult
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authRemoteDataSource: AuthRemoteDataSource,
    private val baseApiResponse: BaseApiResponse
) : AuthRepository {


    override suspend fun login(loginData: LoginData): DomainResult<User> {

        return when (val result = baseApiResponse.safeApiCall {
            authRemoteDataSource.login(loginData.toRequest())
        }) {
            is NetworkResult.Success -> {
                val dto = result.result

                // сохранение токена реализовать

                DomainResult.Success(dto.user.toUser())
            }

            is NetworkResult.Error -> {
                DomainResult.Error(mapAuthError(result.code))
            }
        }
    }

    override suspend fun registration(registrationData: RegistrationData): DomainResult<User> {

        return when (val result = baseApiResponse.safeApiCall {
            authRemoteDataSource.register(registrationData.toRequest())
        }) {
            is NetworkResult.Success -> {
                val dto = result.result

                // сохранение токена реализовать

                DomainResult.Success(dto.user.toUser())
            }

            is NetworkResult.Error -> {
                DomainResult.Error(mapAuthError(result.code))
            }
        }
    }

    override suspend fun logout() {

        // реализовать выход из аккаунта
    }

    private fun mapAuthError(code: Int?): DomainError {
        return when (code) {
            401 -> DomainError.Auth.InvalidCredentials
            403 -> DomainError.Unauthorized
            in 500..599 -> DomainError.ServerError
            null -> DomainError.NetworkError
            else -> DomainError.Unknown
        }
    }
}