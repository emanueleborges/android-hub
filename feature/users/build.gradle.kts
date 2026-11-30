plugins {
    id("androidhub.android.feature")
}

android {
    namespace = "com.emanueleborges.androidhub.feature.users"
}

dependencies {
    implementation(projects.core.ads)
    implementation(libs.coil.compose)
}
