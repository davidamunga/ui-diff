package com.example.tidepool

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Screen(title: String, content: @Composable ColumnScope.() -> Unit) {
  Column(
    Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
  ) {
    TopBar(title)
    Column(Modifier.padding(horizontal = 20.dp, vertical = 16.dp), verticalArrangement = Arrangement.spacedBy(16.dp), content = content)
  }
}

@Composable
fun TopBar(title: String) {
  Row(
    Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surface).padding(horizontal = 20.dp, vertical = 14.dp),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Box(Modifier.size(28.dp).background(MaterialTheme.colorScheme.primary, RoundedCornerShape(8.dp)))
    Spacer(Modifier.width(10.dp))
    Text("Tidepool", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = MaterialTheme.colorScheme.onSurface)
    Spacer(Modifier.weight(1f))
    Text(title, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 14.sp)
  }
  HorizontalDivider(color = MaterialTheme.colorScheme.outline)
}

@Composable
fun TideCard(modifier: Modifier = Modifier, highlight: Boolean = false, content: @Composable ColumnScope.() -> Unit) {
  val c = MaterialTheme.colorScheme
  Column(
    modifier.fillMaxWidth()
      .background(c.surface, RoundedCornerShape(Tide.radius))
      .border(if (highlight) 2.dp else 1.dp, if (highlight) c.primary else c.outline, RoundedCornerShape(Tide.radius))
      .padding(18.dp),
    verticalArrangement = Arrangement.spacedBy(6.dp),
    content = content,
  )
}

@Composable
fun PrimaryButton(text: String, modifier: Modifier = Modifier) =
  Button(onClick = {}, modifier = modifier, shape = RoundedCornerShape(10.dp)) { Text(text, fontWeight = FontWeight.SemiBold) }

@Composable
fun GhostButton(text: String, modifier: Modifier = Modifier) =
  OutlinedButton(
    onClick = {}, modifier = modifier, shape = RoundedCornerShape(10.dp),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
  ) { Text(text, color = MaterialTheme.colorScheme.onSurface) }

@Composable
fun Muted(text: String, size: Int = 14) = Text(text, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = size.sp, lineHeight = (size * 1.45).sp)

@Composable
fun Heading(text: String, size: Int = 24) = Text(text, fontSize = size.sp, lineHeight = (size * 1.2).sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
