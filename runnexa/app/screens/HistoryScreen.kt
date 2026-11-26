package com.runnexa.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.runnexa.app.data.repository.ActivityRepository
import com.runnexa.app.ui.components.ActivityRow
import com.runnexa.app.ui.theme.RunnexaColors

@Composable
fun HistoryScreen(repository: ActivityRepository, onOpenActivity: (String) -> Unit) {
    val activities by repository.observeAll().collectAsState(initial = emptyList())
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("ACTIVITY HISTORY", style = MaterialTheme.typography.headlineSmall)
                Text("Your activities saved on this device", color = RunnexaColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
            }
        }
        if (activities.isEmpty()) {
            item {
                Text("No activities yet. Your saved activities will appear here.", modifier = Modifier.padding(top = 24.dp), color = RunnexaColors.TextSecondary)
            }
        } else {
            items(activities, key = { it.id }) { activity ->
                ActivityRow(activity = activity, onClick = { onOpenActivity(activity.id) })
            }
        }
    }
}
