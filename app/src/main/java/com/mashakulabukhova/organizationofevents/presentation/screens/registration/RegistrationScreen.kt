package com.mashakulabukhova.organizationofevents.presentation.screens.registration

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mashakulabukhova.organizationofevents.presentation.screens.components.textfield.AppTextField


//@Composable
//fun RegistrationScreen(
//    modifier: Modifier = Modifier
//) {
//    Column(
//        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp)
//    ) {
//        AuthHeader()
//    }
//
//}

@Composable
fun AuthScreen(viewModel: AuthViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Column(modifier = Modifier.fillMaxSize()) {
        // Логотип и заголовок (вне переключателя)
        AuthHeader()

        Spacer(Modifier.height(24.dp))

        // Переключатель
        AuthTabSwitcher(
            selectedTab = state.selectedTab,
            onTabSelected = viewModel::onTabSelected
        )

        Spacer(Modifier.height(16.dp))

        // Поля ввода (показываем в зависимости от вкладки)
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            // Поля для регистрации
            if (state.selectedTab == AuthTab.REGISTER) {
                AppTextField(
                    value = state.name,
                    onValueChange = viewModel::onNameChange
                )
                Spacer(Modifier.height(8.dp))
                AppTextField(
                    value = state.surname,
                    onValueChange = viewModel::onSurnameChange,
                )
                Spacer(Modifier.height(8.dp))
                AppTextField(
                    value = state.username,
                    onValueChange = viewModel::onUsernameChange,
                )
                Spacer(Modifier.height(8.dp))
            }

            // Общие поля
            AppTextField(
                value = state.email,
                onValueChange = viewModel::onEmailChange,
            )
            Spacer(Modifier.height(8.dp))
            AppTextField(
                value = state.password,
                onValueChange = viewModel::onPasswordChange,
                visualTransformation = PasswordVisualTransformation()
            )

            // Чекбокс
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = state.rememberMe,
                    onCheckedChange = viewModel::onRememberMeChange
                )
                Text("Запомнить меня")
            }

            // Кнопка
            Button(
                onClick = viewModel::onSubmit,
                modifier = Modifier.fillMaxWidth(),
                enabled = !state.isLoading
            ) {
                Text(
                    text = if (state.selectedTab == AuthTab.LOGIN) "Войти" else "Зарегистрироваться"
                )
            }
        }
    }
}