package com.mashakulabukhova.organizationofevents.domain.error

sealed interface DomainError {

    // Сетевые/технические ошибки — общие для всех фич
    data object NetworkError : DomainError
    data object ServerError : DomainError
    data object Unauthorized : DomainError
    data object Unknown : DomainError

    // Ошибки авторизации
    sealed interface Auth : DomainError {
        data object InvalidCredentials : Auth
        data object PasswordTooShort : Auth
        data object EmailAlreadyExists : Auth
    }

    // Ошибки событий
    sealed interface Event : DomainError {
        data object EventNotFound : Event
        data object EventIsFull : Event
        data object NotEventOwner : Event
        data object InvalidEventDate : Event
    }

    // Ошибки людей/друзей
    sealed interface Friend : DomainError {
        data object UserNotFound : Friend
        data object AlreadyFriends : Friend
        data object CannotAddSelf : Friend
    }
}