package com.mashakulabukhova.organizationofevents.domain.utils

import com.mashakulabukhova.organizationofevents.domain.error.DomainError

sealed class DomainResult<out T> {
    data class Success<T>(val data: T) : DomainResult<T>()
    data class Error(val error: DomainError) : DomainResult<Nothing>()
}