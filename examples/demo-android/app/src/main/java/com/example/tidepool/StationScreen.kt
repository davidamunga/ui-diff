package com.example.tidepool

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val levels = listOf(0.42f, 0.55f, 0.7f, 0.84f, 0.92f, 0.86f, 0.71f, 0.52f, 0.38f, 0.3f, 0.36f, 0.5f)
private val readings = listOf(
  Triple("Pier 7 gauge", "2.41 m", "+0.12"),
  Triple("North buoy", "1.98 m", "+0.04"),
  Triple("Harbor mouth", "2.77 m", "−0.08"),
)

@Composable
fun StationScreen() = Screen("Stations") {
  Heading("Morning, crew")
  Muted("High tide at 11:42. Three stations reporting.")
  TideCard {
    Text("Tide level, last 12 hours", fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurface)
    Spacer(Modifier.height(8.dp))
    Row(Modifier.fillMaxWidth().height(120.dp), horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.Bottom) {
      levels.forEach { l ->
        Box(Modifier.weight(1f).fillMaxHeight(l).background(MaterialTheme.colorScheme.primary.copy(alpha = 0.85f), RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp)))
      }
    }
  }
  TideCard {
    readings.forEachIndexed { i, (name, level, delta) ->
      if (i > 0) HorizontalDivider(color = MaterialTheme.colorScheme.outline)
      Row(Modifier.fillMaxWidth().padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
          Text(name, color = MaterialTheme.colorScheme.onSurface, fontWeight = FontWeight.Medium)
          Muted("Updated 2 min ago", 12)
        }
        Text(level, fontWeight = FontWeight.SemiBold, fontSize = 17.sp, color = MaterialTheme.colorScheme.onSurface)
        Spacer(Modifier.width(10.dp))
        Text(delta, fontSize = 13.sp, color = if (delta.startsWith("+")) Tide.success else Tide.warning)
      }
    }
  }
}
