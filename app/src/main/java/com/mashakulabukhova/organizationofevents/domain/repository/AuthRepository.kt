package com.mashakulabukhova.organizationofevents.domain.repository

import com.mashakulabukhova.organizationofevents.domain.entities.LoginData
import com.mashakulabukhova.organizationofevents.domain.entities.RegistrationData
import com.mashakulabukhova.organizationofevents.domain.entities.User
import com.mashakulabukhova.organizationofevents.domain.utils.DomainResult

interface AuthRepository {

    suspend fun registration(registrationData: RegistrationData): DomainResult<User>
    suspend fun login(loginData: LoginData): DomainResult<User>
    suspend fun logout()

}