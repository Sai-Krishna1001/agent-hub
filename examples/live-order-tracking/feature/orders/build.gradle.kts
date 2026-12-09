plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "dev.agenthub.orders.feature"
    compileSdk = 35
    defaultConfig { minSdk = 26 }
}

dependencies { implementation(project(":core:model")) }
