plugins {
    alias(libs.plugins.android.application)
    // O plugin de Compose já gerencia o Kotlin internamente nesta versão
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.galaxy.panictimer"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.galaxy.panictimer"
        minSdk = 33 // Android 13 (Tiramisu)
        targetSdk = 35
        versionCode = 42
        versionName = "1.0-mostly-harmless"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    // Forma mais segura de carregar o Java 17 no Android 13
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    // Removido o bloco kotlinOptions que causava erro de referência
    // O compilador agora herda automaticamente o alvo do Java 17 acima

    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    implementation("androidx.glance:glance-appwidget:1.1.0")
}