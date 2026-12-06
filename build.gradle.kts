plugins {
    alias(libs.plugins.androidApplication) apply false
    alias(libs.plugins.androidLegacyKapt) apply false
    // Select KGP explicitly while Android compilation uses AGP's built-in Kotlin.
    alias(libs.plugins.kotlinJvm) apply false
    alias(libs.plugins.dependencyVersions)
}
