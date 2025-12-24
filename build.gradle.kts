plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    // Ensure this matches the version the error mentioned (2.0.21)
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.21" apply false
}