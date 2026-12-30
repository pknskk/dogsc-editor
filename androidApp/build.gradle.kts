plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

val dogscKeystorePath = System.getenv("DOGSC_KEYSTORE_PATH")
val dogscKeystorePassword = System.getenv("DOGSC_KEYSTORE_PASSWORD")
val dogscKeyAlias = System.getenv("DOGSC_KEY_ALIAS")
val dogscKeyPassword = System.getenv("DOGSC_KEY_PASSWORD")

val hasFixedSigning =
    !dogscKeystorePath.isNullOrBlank() &&
    !dogscKeystorePassword.isNullOrBlank() &&
    !dogscKeyAlias.isNullOrBlank() &&
    !dogscKeyPassword.isNullOrBlank()

android {
    namespace = "dogsc.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "io.github.halichina.dogsc"
        minSdk = 26
        targetSdk = 35
        versionCode = 3
        versionName = "0.3.0"
    }

    signingConfigs {
        if (hasFixedSigning) {
            create("fixed") {
                storeFile = file(dogscKeystorePath)
                storePassword = dogscKeystorePassword
                keyAlias = dogscKeyAlias
                keyPassword = dogscKeyPassword
            }
        }
    }

    buildTypes {
        debug {
            if (hasFixedSigning) {
                signingConfig = signingConfigs.named("fixed").get()
            }
        }

        release {
            isMinifyEnabled = false
            if (hasFixedSigning) {
                signingConfig = signingConfigs.named("fixed").get()
            }
        }
    }

    buildFeatures {
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation(project(":core"))
    implementation(project(":ui"))
    implementation(libs.androidx.activity.compose)
    implementation(libs.media3.exoplayer)
    implementation(libs.media3.transformer)
    implementation(libs.media3.ui)
    implementation(platform("androidx.compose:compose-bom:2024.10.00"))
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.runtime:runtime")
}
