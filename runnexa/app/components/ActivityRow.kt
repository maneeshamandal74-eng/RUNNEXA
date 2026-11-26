package com.runnexa.app.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsBike
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.material.icons.filled.Hiking
import androidx.compose.material.icons.filled.RunCircle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.runnexa.app.data.local.ActivityEntity
import com.runnexa.app.ui.format.displayTitle
import com.runnexa.app.ui.format.formatActivityDate
import com.runnexa.app.ui.format.formatDistance
import com.runnexa.app.ui.format.formatDuration
import com.runnexa.app.ui.format.formatPace
import com.runnexa.app.ui.theme.RunnexaColors

@Composable
fun ActivityRow(activity: ActivityEntity, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth().clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = RunnexaColors.Surface),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = activityIcon(activity.type),
                contentDescription = null,
                tint = RunnexaColors.Primary,
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(activity.displayTitle(), style = MaterialTheme.typography.titleMedium)
                Text(formatActivityDate(activity.startTime), style = MaterialTheme.typography.bodySmall, color = RunnexaColors.TextSecondary)
                Text(
                    "${formatDistance(activity.distanceM)}  ·  ${formatDuration(activity.elapsedSec)}  ·  ${formatPace(activity.avgSpeedMps)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = RunnexaColors.TextSecondary,
                )
            }
        }
    }
}

private fun activityIcon(type: String): ImageVector = when (type.uppercase()) {
    "WALK" -> Icons.Filled.DirectionsWalk
    "CYCLE" -> Icons.Filled.DirectionsBike
    "HIKE" -> Icons.Filled.Hiking
    "INDOOR_RUN", "RUN" -> Icons.Filled.RunCircle
    else -> Icons.Filled.RunCircle
}
