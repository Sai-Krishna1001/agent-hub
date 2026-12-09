plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "dev.agenthub.orders.model"
    compileSdk = 35
    defaultConfig { minSdk = 26 }
}
