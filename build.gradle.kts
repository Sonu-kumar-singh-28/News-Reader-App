
buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        // Safe Args Plugin
        classpath("androidx.navigation:navigation-safe-args-gradle-plugin:2.8.3")
    }
}

plugins {
    id("com.android.application") version "8.6.1" apply false
    id("org.jetbrains.kotlin.android") version "2.0.21" apply false
    // KSP version
    id("com.google.devtools.ksp") version "2.0.21-1.0.26" apply false
    // KAPT
    id("org.jetbrains.kotlin.kapt") version "2.0.21" apply false
}