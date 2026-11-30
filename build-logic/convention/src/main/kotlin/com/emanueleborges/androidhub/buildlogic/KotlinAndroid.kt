package com.emanueleborges.androidhub.buildlogic

import com.android.build.api.dsl.CommonExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Project
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

object AndroidHubConfig {
    const val COMPILE_SDK = 35
    const val MIN_SDK = 24
    const val TARGET_SDK = 35
    val JAVA_VERSION = JavaVersion.VERSION_17
    val JVM_TARGET = JvmTarget.JVM_17
}

/** Configuração comum a todos os módulos Android (app e libraries). */
internal fun Project.configureKotlinAndroid(extension: CommonExtension<*, *, *, *, *, *>) {
    extension.apply {
        compileSdk = AndroidHubConfig.COMPILE_SDK
        defaultConfig {
            minSdk = AndroidHubConfig.MIN_SDK
        }
        compileOptions {
            sourceCompatibility = AndroidHubConfig.JAVA_VERSION
            targetCompatibility = AndroidHubConfig.JAVA_VERSION
        }
    }
    configureKotlinCompile()
}

/** Configuração para módulos Kotlin puros (sem Android). */
internal fun Project.configureKotlinJvm() {
    extensions.configure<JavaPluginExtension> {
        sourceCompatibility = AndroidHubConfig.JAVA_VERSION
        targetCompatibility = AndroidHubConfig.JAVA_VERSION
    }
    configureKotlinCompile()
}

private fun Project.configureKotlinCompile() {
    tasks.withType<KotlinCompile>().configureEach {
        compilerOptions {
            jvmTarget.set(AndroidHubConfig.JVM_TARGET)
        }
    }
}
