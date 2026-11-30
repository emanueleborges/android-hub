// Módulo Kotlin puro: o domínio não conhece Android, Room nem Retrofit.
plugins {
    id("androidhub.jvm.library")
}

dependencies {
    api(libs.kotlinx.coroutines.core)
}
