package com.mashakulabukhova.organizationofevents.presentation.screens.registration

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class AuthUiState(
    val selectedTab: AuthTab = AuthTab.LOGIN,
    val name: String = "",
    val surname: String = "",
    val username: String = "",
    val email: String = "",
    val password: String = "",
    val rememberMe: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class AuthViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    // Переключение вкладок
    fun onTabSelected(tab: AuthTab) {
        _uiState.update { it.copy(selectedTab = tab, errorMessage = null) }
    }

    // Обновление полей
    fun onNameChange(value: String) = _uiState.update { it.copy(name = value) }
    fun onSurnameChange(value: String) = _uiState.update { it.copy(surname = value) }
    fun onUsernameChange(value: String) = _uiState.update { it.copy(username = value) }
    fun onEmailChange(value: String) = _uiState.update { it.copy(email = value) }
    fun onPasswordChange(value: String) = _uiState.update { it.copy(password = value) }
    fun onRememberMeChange(value: Boolean) = _uiState.update { it.copy(rememberMe = value) }

    // Отправка формы
    fun onSubmit() {
        val state = _uiState.value
        if (state.selectedTab == AuthTab.REGISTER) {
            // Логика регистрации
            if (state.name.isBlank() || state.username.isBlank()) {
                _uiState.update { it.copy(errorMessage = "Заполните все поля") }
                return
            }
            // ... вызов API
        } else {
            // Логика входа
        }
    }
}