package com.runnexa.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.runnexa.app.ui.theme.RunnexaColors
import com.runnexa.app.ui.theme.RunnexaTheme

/** Group 1 shell: proves theme + Room wiring. Replaced by the real navigation in Group 2. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val repo = (application as RunnexaApp).activityRepository
        setContent {
            RunnexaTheme {
                val list by repo.observeAll().collectAsState(initial = emptyList())
                Column(
                    Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text("RUNNEXA", style = MaterialTheme.typography.headlineLarge, color = RunnexaColors.Primary)
                    Text(getString(R.string.tagline), style = MaterialTheme.typography.labelSmall, color = RunnexaColors.TextSecondary)
                    Spacer(Modifier.height(24.dp))
                    Text("Saved activities: ${list.size}", color = RunnexaColors.TextPrimary)
                }
            }
        }
    }
}
