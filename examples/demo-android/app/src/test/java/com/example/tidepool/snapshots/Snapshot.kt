package com.example.tidepool.snapshots

import androidx.compose.runtime.Composable
import app.cash.paparazzi.DeviceConfig
import app.cash.paparazzi.Paparazzi
import com.example.tidepool.TidepoolTheme
import org.junit.Rule

// Each screen is recorded on a Pixel 5 in light and dark. ui-diff reads the file names
// (…_Home_light.png, …_Home_dark.png) to group the two as one screen.
abstract class Snapshot(private val screen: @Composable () -> Unit) {
  @get:Rule val paparazzi = Paparazzi(deviceConfig = DeviceConfig.PIXEL_5)

  @org.junit.Test fun light() = paparazzi.snapshot { TidepoolTheme(dark = false) { screen() } }
  @org.junit.Test fun dark() = paparazzi.snapshot { TidepoolTheme(dark = true) { screen() } }
}
