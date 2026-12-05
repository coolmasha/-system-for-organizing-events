package com.mashakulabukhova.organizationofevents.presentation.screens.events

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.mashakulabukhova.organizationofevents.domain.entities.Event
import kotlin.time.Clock

val myEvent = Event(
    id = "1",
    title = "New Event",
    description = "Description",
    location = "location",
    date = System.currentTimeMillis(),
    category = "Category",
    photo = "Photo"
)

@Composable
fun EventScreen() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        EventCardWithoutPhoto(event = myEvent)
    }
}