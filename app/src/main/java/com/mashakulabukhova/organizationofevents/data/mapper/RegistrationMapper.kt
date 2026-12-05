package com.mashakulabukhova.organizationofevents.data.mapper

import com.mashakulabukhova.organizationofevents.data.remote.RegistrationRequest
import com.mashakulabukhova.organizationofevents.domain.entities.RegistrationData

fun RegistrationData.toRequest(): RegistrationRequest {
    return RegistrationRequest(
        username = this.username,
        firstName = this.firstName,
        lastName = this.lastName,
        email = this.email,
        password = this.password
    )
}