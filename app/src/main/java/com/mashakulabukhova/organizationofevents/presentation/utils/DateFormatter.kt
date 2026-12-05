package com.mashakulabukhova.organizationofevents.presentation.utils

import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.concurrent.TimeUnit

object DateFormatter {

    private val millisInHour = TimeUnit.HOURS.toMillis(1)
    private val millisInDay = TimeUnit.DAYS.toMillis(1)
    private val formatter = SimpleDateFormat.getDateInstance(DateFormat.SHORT)

    fun formatDateToString(timestamp: Long) : String {
        val now = System.currentTimeMillis()

        val diff = now - timestamp

        return when {
            diff < millisInHour -> "Скоро начало"
            diff < millisInDay -> {
                val hours = TimeUnit.MILLISECONDS.toHours(diff)
                "$hours часов до начала"
            }
            else -> {
                formatter.format(timestamp)
            }
        }
    }

    fun formatCurrentDate(): String {
        return formatter.format(System.currentTimeMillis())
    }
}