package com.example.tidepool

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val features = listOf(
  "Live tide charts" to "See every sensor on the coast update in real time, down to the minute.",
  "Smart alerts" to "Get a message before the water reaches the threshold you care about.",
  "Team spaces" to "Share dashboards with your crew and keep notes next to the data.",
)

@Composable
fun HomeScreen() = Screen("Home") {
  Text("COASTAL MONITORING FOR SMALL TEAMS", color = MaterialTheme.colorScheme.primary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
  Heading("Know the water before you get there.", 30)
  Muted("Tidepool collects readings from tide gauges and buoys and turns them into one calm, clear view.", 16)
  Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
    PrimaryButton("Open the demo")
    GhostButton("See pricing")
  }
  Spacer(Modifier.height(4.dp))
  features.forEach { (title, body) ->
    TideCard {
      Text(title, fontWeight = FontWeight.SemiBold, fontSize = 17.sp, color = MaterialTheme.colorScheme.onSurface)
      Muted(body)
    }
  }
}
