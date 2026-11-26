package com.runnexa.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.runnexa.app.data.local.ActivityEntity
import com.runnexa.app.data.repository.ActivityRepository
import com.runnexa.app.ui.components.ActivityRow
import com.runnexa.app.ui.format.formatDistance
import com.runnexa.app.ui.format.formatDuration
import com.runnexa.app.ui.theme.RunnexaColors
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

@Composable
fun HomeScreen(
    repository: ActivityRepository,
    onOpenHistory: () -> Unit,
    onOpenActivity: (String) -> Unit,
    onOpenRecord: () -> Unit,
) {
    val activities by repository.observeAll().collectAsState(initial = emptyList())
    val todayStart = startOfDayMillis(LocalDate.now())
    val weekStart = startOfDayMillis(LocalDate.now().with(java.time.DayOfWeek.MONDAY))
    val monthStart = startOfDayMillis(LocalDate.now().withDayOfMonth(1))
    val today = activities.filter { it.startTime >= todayStart }
    val week = activities.filter { it.startTime >= weekStart }
    val month = activities.filter { it.startTime >= monthStart }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("RUNNEXA", style = MaterialTheme.typography.headlineLarge, color = RunnexaColors.Primary)
                Text("MOVE FURTHER. TRACK SMARTER.", style = MaterialTheme.typography.labelSmall, color = RunnexaColors.TextSecondary)
            }
        }
        item {
            Button(
                onClick = onOpenRecord,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = RunnexaColors.Primary),
            ) {
                androidx.compose.material3.Icon(Icons.Filled.Add, contentDescription = null)
                Text("  START AN ACTIVITY", color = RunnexaColors.Background)
            }
        }
        item {
            Text("YOUR OVERVIEW", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatCard("TODAY", formatDistance(today.sumOf { it.distanceM }), "${today.size} activities", Modifier.weight(1f))
                    StatCard("THIS WEEK", formatDistance(week.sumOf { it.distanceM }), "${week.size} activities", Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatCard("THIS MONTH", formatDistance(month.sumOf { it.distanceM }), "${month.size} activities", Modifier.weight(1f))
                    StatCard("TOTAL TIME", formatDuration(activities.sumOf { it.elapsedSec }), "${activities.size} activities", Modifier.weight(1f))
                }
            }
        }
        item {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Text("RECENT ACTIVITIES", style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                TextButton(onClick = onOpenHistory) { Text("See all", color = RunnexaColors.Primary) }
            }
        }
        if (activities.isEmpty()) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = RunnexaColors.Surface)) {
                    Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Your first activity starts here", style = MaterialTheme.typography.titleMedium)
                        Text("Saved runs, walks and rides will appear here. Your activity history is stored on this device.", color = RunnexaColors.TextSecondary, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        } else {
            items(activities.take(5), key = { it.id }) { activity ->
                ActivityRow(activity = activity, onClick = { onOpenActivity(activity.id) })
            }
        }
    }
}

@Composable
private fun StatCard(label: String, value: String, detail: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier, colors = CardDefaults.cardColors(containerColor = RunnexaColors.Surface)) {
        Column(Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(label, style = MaterialTheme.typography.labelSmall, color = RunnexaColors.TextSecondary)
            Text(value, style = MaterialTheme.typography.titleLarge, color = RunnexaColors.Primary)
            Text(detail, style = MaterialTheme.typography.bodySmall, color = RunnexaColors.TextSecondary)
        }
    }
}

private fun startOfDayMillis(date: LocalDate): Long = date.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()
