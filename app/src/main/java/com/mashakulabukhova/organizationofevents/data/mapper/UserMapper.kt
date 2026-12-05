package com.mashakulabukhova.organizationofevents.data.mapper

import com.mashakulabukhova.organizationofevents.data.remote.dto.UserDto
import com.mashakulabukhova.organizationofevents.domain.entities.User

fun UserDto.toUser(): User {

    return User(
        id = this.id,
        username = this.username,
        firstName = this.firstName,
        lastName = this.lastName,
        email = this.email,
        avatar = this.avatar
    )
}

//fun User.toUserDto(): UserDto {
//
//    return UserDto(
//        id = this.id
//    )
//}