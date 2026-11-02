plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.gms.google-services")
}

android {
    namespace = "br.unisanta.projeto"
    compileSdk = 34

    defaultConfig {
        applicationId = "br.unisanta.projeto"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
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
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.core:core-ktx:1.13.1")

    // Firebase BoM: gerencia as versões das bibliotecas Firebase
    implementation(platform("com.google.firebase:firebase-bom:33.5.1"))
    implementation("com.google.firebase:firebase-auth")

    // FirebaseUI (tela de login pronta)
    implementation("com.firebaseui:firebase-ui-auth:8.0.2")

    // Necessário para o login com Google
    implementation("com.google.android.gms:play-services-auth:21.2.0")
}
