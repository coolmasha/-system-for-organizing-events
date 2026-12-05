package com.mashakulabukhova.organizationofevents.data.remote

data class RegistrationRequest(
    val username: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val password: String
)
