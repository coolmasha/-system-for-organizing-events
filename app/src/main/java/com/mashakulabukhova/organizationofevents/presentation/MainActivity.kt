package com.mashakulabukhova.organizationofevents.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.mashakulabukhova.organizationofevents.presentation.screens.events.EventScreen
import com.mashakulabukhova.organizationofevents.presentation.screens.registration.AuthScreen
import com.mashakulabukhova.organizationofevents.presentation.theme.OrganizationOfEventsTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OrganizationOfEventsTheme {
//                EventScreen()
                AuthScreen()
            }
        }
    }
}