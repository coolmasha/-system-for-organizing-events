package com.mashakulabukhova.organizationofevents.domain.entities


data class Event(
    val id: String,
    val title: String,
    val description: String,
    val location: String,
    val date: Long,
    val category: String,
    val photo: String
)
