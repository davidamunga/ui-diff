package com.example.tidepool

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class Plan(val name: String, val price: String, val features: List<String>, val cta: String, val highlight: Boolean = false)

private val plans = listOf(
  Plan("Starter", "$0", listOf("3 sensors", "7 days of history", "Email alerts"), "Start free"),
  Plan("Crew", "$24", listOf("25 sensors", "1 year of history", "SMS + email alerts"), "Start trial", highlight = true),
  Plan("Harbor", "$99", listOf("Unlimited sensors", "Full history", "Priority support"), "Contact sales"),
)

@Composable
fun PricingScreen() = Screen("Pricing") {
  Heading("Pricing that grows with your crew")
  Muted("Pay for the sensors you watch. Every plan includes the full dashboard.")
  plans.forEach { p ->
    TideCard(highlight = p.highlight) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Text(p.name, fontWeight = FontWeight.SemiBold, fontSize = 17.sp, color = MaterialTheme.colorScheme.onSurface)
        if (p.highlight) {
          Spacer(Modifier.width(8.dp))
          Text(
            "Most popular", fontSize = 12.sp, color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(50)).padding(horizontal = 8.dp, vertical = 2.dp),
          )
        }
      }
      Row(verticalAlignment = Alignment.Bottom) {
        Text(p.price, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
        Muted(" /month")
      }
      Muted(p.features.joinToString("  ·  "))
      Spacer(Modifier.height(4.dp))
      if (p.highlight) PrimaryButton(p.cta, Modifier.fillMaxWidth()) else GhostButton(p.cta, Modifier.fillMaxWidth())
    }
  }
}
