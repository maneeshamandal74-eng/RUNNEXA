package com.runnexa.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.runnexa.app.ui.theme.RunnexaColors

@Composable
fun ComingSoonScreen(title: String, description: String) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Text(title, style = MaterialTheme.typography.headlineSmall, color = RunnexaColors.Primary)
        Text(description, style = MaterialTheme.typography.bodyLarge, color = RunnexaColors.TextSecondary)
        Text("This section is planned for a later RUNNEXA milestone. No demo data is shown here.", style = MaterialTheme.typography.bodySmall, color = RunnexaColors.TextSecondary)
    }
}
