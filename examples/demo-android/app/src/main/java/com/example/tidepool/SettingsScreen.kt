package com.example.tidepool

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen() = Screen("Settings") {
  Heading("Settings")
  TideCard {
    Text("Profile", fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurface)
    OutlinedTextField(value = "Ada Moreno", onValueChange = {}, label = { Text("Name") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = "ada@tidepool.example", onValueChange = {}, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = "", onValueChange = {}, label = { Text("Phone (for SMS alerts)") }, modifier = Modifier.fillMaxWidth())
  }
  TideCard {
    Text("Alerts", fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurface)
    Toggle("Email me when a threshold is crossed", true)
    Toggle("Daily summary at 7:00", false)
  }
  PrimaryButton("Save changes", Modifier.fillMaxWidth())
}

@Composable
private fun Toggle(label: String, on: Boolean) =
  Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
    Text(label, Modifier.weight(1f), color = MaterialTheme.colorScheme.onSurface)
    Switch(checked = on, onCheckedChange = {})
  }
