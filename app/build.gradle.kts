plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "id.antasari.p7modern_230104040213"
    compileSdk = 34

    defaultConfig {
        applicationId = "id.antasari.p7modern_230104040213"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.12"
    }

    kotlinOptions {
        jvmTarget = "1.8"
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {

    // ⬇️ COMPOSE BOM WAJIB DI ATAS SEBELUM LIB LAIN
    implementation(platform("androidx.compose:compose-bom:2024.09.01"))

    // MATERIAL 3
    implementation("androidx.compose.material3:material3")

    // COMPOSE UI
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    debugImplementation("androidx.compose.ui:ui-tooling")

    // LIFECYCLE
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.7.0")

    // ⭐ COIL — TIDAK PERLU VERSI KARENA SUDAH MENGIKUTI BOM
    implementation("io.coil-kt:coil-compose:2.6.0")

    // NAVIGATION COMPOSE
    implementation("androidx.navigation:navigation-compose:2.7.7")
    implementation("com.google.accompanist:accompanist-navigation-animation:0.34.0")

    // ACTIVITY COMPOSE
    implementation("androidx.activity:activity-compose:1.9.0")

    // ICONS
    implementation("androidx.compose.material:material-icons-extended")
}
