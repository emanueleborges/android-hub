plugins {
    id("androidhub.android.application")
    id("androidhub.android.compose")
    id("androidhub.android.hilt")
}

android {
    namespace = "com.emanueleborges.androidhub"

    defaultConfig {
        applicationId = "com.emanueleborges.androidhub"
        versionCode = 1
        versionName = "1.0"

        // Definido em gradle.properties (IDs de teste); sobrescreva em ~/.gradle/gradle.properties.
        manifestPlaceholders["admobAppId"] = providers.gradleProperty("admobAppId").get()
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
}

dependencies {
    implementation(projects.feature.users)
    implementation(projects.core.data)
    implementation(projects.core.designsystem)
    implementation(projects.core.ads)

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
}
