import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.hilt)          // ✅
    alias(libs.plugins.kotlin.kapt)   // ✅

}

android {
    namespace = "com.chicagojoker.pawrtner"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.chicagojoker.pawrtner"
        minSdk = 27
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
        val props = Properties().apply {
            val f = rootProject.file("local.properties")
            if (f.exists()) f.inputStream().use(::load)
        }
        val apiKey = props.getProperty("DOGS_API_KEY") ?: ""

        buildConfigField("String", "DOGS_API_KEY", "\"$apiKey\"")
        buildConfigField("String", "DOGS_BASE_URL", "\"https://api.api-ninjas.com/v1/\"")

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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)

    //Navigation Compose
    implementation (libs.androidx.navigation.compose)

    //SPLASH SCREEN
    implementation(libs.androidx.core.splashscreen)

    //Retrofit Dependencies
    implementation (libs.retrofit)
    implementation (libs.converter.gson)
    // For logging network requests and responses (optional but recommended for debugging)
    implementation (libs.logging.interceptor)

    //Hilt
    implementation(libs.hilt.android)
    kapt(libs.hilt.android.compiler)
    implementation(libs.hilt.navigation.compose)

    //Lottie
    implementation(libs.lottie.compose)

    //Coil
    implementation(libs.coil.compose)




    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}