plugins {
    alias(libs.plugins.androidApp)
}

android {
    namespace = "com.example.appclimamoderno" // ⚠️ ATENÇÃO: Verifique seu namespace
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.appclimamoderno" // ⚠️ ATENÇÃO: Verifique seu ID
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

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
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    buildFeatures {
        viewBinding = true
    }
}

// Este bloco está com os comentários corrigidos
dependencies {

    // Dependências Padrão
    implementation(libs.core.ktx)
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    // Splash Screen
    implementation(libs.core.splashscreen)

    // --- NOSSAS DEPENDÊNCIAS DA APO ---

    // REQUISITOS DA APO
    implementation(libs.recyclerview)
    implementation(libs.cardview)

    // Networking (API)
    implementation(libs.retrofit)
    implementation(libs.converter.gson)

    // Mapas (Google Maps)
    implementation(libs.play.services.maps)

    // QR Code (Zxing) - USANDO O APELIDO 'zxing'
    implementation(libs.zxing)

    // NOSSA MELHORIA ("Mais Bonito")
    // Glide (Imagens)
    implementation(libs.glide)

    // ViewPager2 (Abas)
    implementation(libs.viewpager2)

    implementation("com.journeyapps:zxing-android-embedded:4.3.0")
}