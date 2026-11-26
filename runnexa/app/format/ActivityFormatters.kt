package com.runnexa.app.ui.format

import com.runnexa.app.data.local.ActivityEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun formatDistance(metres: Double): String = when {
    metres >= 10_000 -> String.format(Locale.getDefault(), "%.2f km", metres / 1000.0)
    metres >= 1000 -> String.format(Locale.getDefault(), "%.2f km", metres / 1000.0)
    else -> String.format(Locale.getDefault(), "%.0f m", metres.coerceAtLeast(0.0))
}

fun formatDuration(totalSeconds: Long): String {
    val safe = totalSeconds.coerceAtLeast(0)
    val hours = safe / 3600
    val minutes = (safe % 3600) / 60
    val seconds = safe % 60
    return if (hours > 0) String.format(Locale.getDefault(), "%d:%02d:%02d", hours, minutes, seconds)
    else String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds)
}

fun formatPace(avgSpeedMps: Double): String {
    if (avgSpeedMps <= 0.0) return "—"
    val secondsPerKm = (1000.0 / avgSpeedMps).toLong()
    return String.format(Locale.getDefault(), "%d:%02d /km", secondsPerKm / 60, secondsPerKm % 60)
}

fun formatActivityType(raw: String): String = raw.lowercase(Locale.getDefault())
    .replace('_', ' ')
    .replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }

fun formatActivityDate(timeMillis: Long): String =
    SimpleDateFormat("EEE, d MMM · h:mm a", Locale.getDefault()).format(Date(timeMillis))

fun ActivityEntity.displayTitle(): String = title.ifBlank { formatActivityType(type) }
