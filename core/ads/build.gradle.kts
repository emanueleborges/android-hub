plugins {
    id("androidhub.android.library")
    id("androidhub.android.compose")
}

android {
    namespace = "com.emanueleborges.androidhub.core.ads"

    defaultConfig {
        // Definido em gradle.properties (ID de teste); sobrescreva em ~/.gradle/gradle.properties.
        val bannerId = providers.gradleProperty("admobBannerId").get()
        buildConfigField("String", "ADMOB_BANNER_ID", "\"$bannerId\"")
    }
    buildFeatures {
        buildConfig = true
    }
}

dependencies {
    api(libs.play.services.ads)
    implementation(libs.kotlinx.coroutines.android)
}
