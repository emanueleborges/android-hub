plugins {
    id("androidhub.android.library")
    id("androidhub.android.hilt")
}

android {
    namespace = "com.emanueleborges.androidhub.core.data"
    buildFeatures {
        buildConfig = true
    }
}

dependencies {
    api(projects.core.domain)

    implementation(libs.room.runtime)
    implementation(libs.room.ktx)
    ksp(libs.room.compiler)

    implementation(libs.retrofit)
    implementation(libs.retrofit.converter.gson)
    implementation(libs.okhttp.logging)
    implementation(libs.kotlinx.coroutines.android)

    testImplementation(libs.junit)
    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation(libs.mockk)
}
