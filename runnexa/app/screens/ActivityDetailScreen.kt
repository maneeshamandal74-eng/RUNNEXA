package com.runnexa.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.runnexa.app.data.repository.ActivityRepository
import com.runnexa.app.ui.format.displayTitle
import com.runnexa.app.ui.format.formatActivityDate
import com.runnexa.app.ui.format.formatDistance
import com.runnexa.app.ui.format.formatDuration
import com.runnexa.app.ui.format.formatPace
import com.runnexa.app.ui.format.formatActivityType
import com.runnexa.app.ui.theme.RunnexaColors
import kotlinx.coroutines.launch

@Composable
fun ActivityDetailScreen(
    activityId: String,
    repository: ActivityRepository,
    onBack: () -> Unit,
) {
    val activity by repository.observe(activityId).collectAsState(initial = null)
    val points by repository.observePoints(activityId).collectAsState(initial = emptyList())
    val scope = rememberCoroutineScope()
    var showDeleteDialog by remember { mutableStateOf(false) }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete activity?") },
            text = { Text("This activity and its saved GPS points will be deleted from this device. This cannot be undone.") },
            confirmButton = {
                TextButton(onClick = {
                    showDeleteDialog = false
                    scope.launch {
                        repository.delete(activityId)
                        onBack()
                    }
                }) { Text("Delete", color = RunnexaColors.Error) }
            },
            dismissButton = { TextButton(onClick = { showDeleteDialog = false }) { Text("Cancel") } },
        )
    }

    val item = activity
    if (item == null) {
        Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("Activity not found", style = MaterialTheme.typography.titleLarge)
            Text("It may have been deleted.", color = RunnexaColors.TextSecondary)
            OutlinedButton(onClick = onBack) { Text("Back") }
        }
        return
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Text(item.displayTitle(), style = MaterialTheme.typography.headlineSmall)
        Text("${formatActivityType(item.type)}  ·  ${formatActivityDate(item.startTime)}", color = RunnexaColors.TextSecondary)
        Spacer(Modifier.height(4.dp))
        Text(formatDistance(item.distanceM), style = MaterialTheme.typography.headlineLarge, color = RunnexaColors.Primary)
        Text("DISTANCE", style = MaterialTheme.typography.labelSmall, color = RunnexaColors.TextSecondary)
        DetailLine("Duration", formatDuration(item.elapsedSec))
        DetailLine("Average pace", formatPace(item.avgSpeedMps))
        DetailLine("Average speed", if (item.avgSpeedMps > 0) String.format("%.1f km/h", item.avgSpeedMps * 3.6) else "—")
        DetailLine("Calories", "${item.calories} kcal")
        DetailLine("Elevation gain", "${item.elevationGainM.toInt()} m")
        DetailLine("Recorded GPS points", points.size.toString())
        DetailLine("Sync status", item.syncState.lowercase().replaceFirstChar { it.uppercase() })
        Spacer(Modifier.weight(1f))
        Text("Route map will be added in Milestone 2. GPS points saved: ${points.size}.", color = RunnexaColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
        Button(
            onClick = { showDeleteDialog = true },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = RunnexaColors.Error),
        ) { Text("Delete activity") }
    }
}

@Composable
private fun DetailLine(label: String, value: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = RunnexaColors.TextSecondary)
        Text(value, style = MaterialTheme.typography.bodyMedium)
    }
}
