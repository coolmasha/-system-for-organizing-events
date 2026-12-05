package com.mashakulabukhova.organizationofevents.domain.entities

data class User(
    val id: String,
    val username: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val avatar: String,
)
