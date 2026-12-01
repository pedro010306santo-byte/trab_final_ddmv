plugins {
    id("com.android.application") version "9.2.1"
}

android {
    namespace = "com.example.planejadorestudos"
    compileSdk = 37
    buildToolsVersion = "37.0.0"

    buildFeatures { viewBinding = true }

    defaultConfig {
        applicationId = "com.example.planejadorestudos"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }
}


