package com.example.tidepool

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// The same palette as the web demo (examples/demo-app/src/styles.css).
private val Light = lightColorScheme(
  background = Color(0xFFF7F8F7),
  surface = Color(0xFFFFFFFF),
  surfaceVariant = Color(0xFFEEF2F1),
  onBackground = Color(0xFF14201E),
  onSurface = Color(0xFF14201E),
  onSurfaceVariant = Color(0xFF5B6B68),
  outline = Color(0xFFDDE4E2),
  primary = Color(0xFF0F766E),
  onPrimary = Color(0xFFFFFFFF),
  error = Color(0xFFB42318),
)

private val Dark = darkColorScheme(
  background = Color(0xFF0D1413),
  surface = Color(0xFF141D1C),
  surfaceVariant = Color(0xFF1B2625),
  onBackground = Color(0xFFE6EEEC),
  onSurface = Color(0xFFE6EEEC),
  onSurfaceVariant = Color(0xFF93A5A1),
  outline = Color(0xFF26332F),
  primary = Color(0xFF2DD4BF),
  onPrimary = Color(0xFF062A26),
  error = Color(0xFFF97066),
)

object Tide {
  val radius = 20.dp
  val success = Color(0xFF067647)
  val warning = Color(0xFFB54708)
}

@Composable
fun TidepoolTheme(dark: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) =
  MaterialTheme(colorScheme = if (dark) Dark else Light, content = content)
