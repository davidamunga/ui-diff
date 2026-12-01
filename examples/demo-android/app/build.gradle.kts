plugins {
  id("com.android.application")
  id("org.jetbrains.kotlin.plugin.compose")
  id("app.cash.paparazzi")
}

android {
  namespace = "com.example.tidepool"
  compileSdk = 37
  defaultConfig {
    applicationId = "com.example.tidepool"
    minSdk = 24
    targetSdk = 36
  }
  buildFeatures { compose = true }
}

dependencies {
  implementation(platform("androidx.compose:compose-bom:2026.09.00"))
  implementation("androidx.compose.material3:material3")
  implementation("androidx.compose.ui:ui")
  implementation("androidx.activity:activity-compose:1.12.0")
}
