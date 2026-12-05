package com.mashakulabukhova.organizationofevents.data.mapper

import com.mashakulabukhova.organizationofevents.data.remote.LoginRequest
import com.mashakulabukhova.organizationofevents.domain.entities.LoginData


fun LoginData.toRequest(): LoginRequest {
    return LoginRequest(
        login = this.login,
        password = this.password
    )
}