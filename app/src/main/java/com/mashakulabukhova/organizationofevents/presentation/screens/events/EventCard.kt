package com.mashakulabukhova.organizationofevents.presentation.screens.events

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.mashakulabukhova.organizationofevents.domain.entities.Event
import com.mashakulabukhova.organizationofevents.presentation.utils.DateFormatter


@Composable
private fun EventCardWithPhoto(
    modifier: Modifier = Modifier,
    event: Event,
    onClick: (String) -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick(event.id)
            },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface,
            disabledContainerColor = MaterialTheme.colorScheme.surface,
            disabledContentColor = MaterialTheme.colorScheme.onSurface
        )
    ) {

    }
}

@Composable
fun EventCardWithoutPhoto(
    modifier: Modifier = Modifier,
    event: Event,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface,
            disabledContainerColor = MaterialTheme.colorScheme.surface,
            disabledContentColor = MaterialTheme.colorScheme.onSurface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 16.dp)
                .background(Color.Red)
        ) {
            TitleCard(title = event.title)
            SubtitleCard(subtitle = event.description)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                LocationCard(location = event.location)
                DateCard(date = event.date)
            }
        }

    }
}

@Composable
fun TitleCard(
    modifier: Modifier = Modifier,
    title: String
) {
    Text(
        text = title,
        modifier = modifier,
        color = MaterialTheme.colorScheme.onSurface
    )
}

@Composable
fun SubtitleCard(
    modifier: Modifier = Modifier,
    subtitle: String
) {
    Text(
        text = subtitle,
        modifier = modifier,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}

@Composable
fun LocationCard(
    modifier: Modifier = Modifier,
    location: String
) {
    Text(
        text = location,
        modifier = modifier,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}

@Composable
fun DateCard(
    modifier: Modifier = Modifier,
    date: Long
) {
    Text(
        text = DateFormatter.formatDateToString(date),
        modifier = modifier,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}