plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "dev.liban.smartisland.pixel"
    compileSdk = 36
    defaultConfig {
        applicationId = "dev.liban.smartisland.pixel"
        minSdk = 29
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0-probe"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}
dependencies {
    compileOnly("de.robv.android.xposed:api:82")
}
