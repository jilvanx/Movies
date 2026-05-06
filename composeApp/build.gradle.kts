import java.util.Properties
import org.gradle.api.DefaultTask
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.OutputDirectory
import org.gradle.api.tasks.TaskAction
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    kotlin("plugin.serialization") version "2.3.20"
}

abstract class GenerateSecretsTask : DefaultTask() {
    @get:Input
    abstract val tmdbAccessToken: Property<String>

    @get:OutputDirectory
    abstract val outputDirectory: DirectoryProperty

    @TaskAction
    fun generate() {
        val token = tmdbAccessToken.get().trim()
        if (token.isEmpty()) {
            throw GradleException(
                "Missing TMDB_ACCESS_TOKEN. Add it to local.properties, pass -PTMDB_ACCESS_TOKEN=..., or set the TMDB_ACCESS_TOKEN environment variable."
            )
        }

        val secretsFile = outputDirectory
            .file("com/example/movies/data/network/Secrets.kt")
            .get()
            .asFile

        secretsFile.parentFile.mkdirs()
        secretsFile.writeText(
            """
            |package com.example.movies.data.network
            |
            |internal object Secrets {
            |    const val TMDB_ACCESS_TOKEN = ${token.toKotlinStringLiteral()}
            |}
            |""".trimMargin()
        )
    }

    private fun String.toKotlinStringLiteral(): String = buildString {
        append('"')
        this@toKotlinStringLiteral.forEach { char ->
            when (char) {
                '\\' -> append("\\\\")
                '"' -> append("\\\"")
                '$' -> {
                    append('\\')
                    append('$')
                }
                '\n' -> append("\\n")
                '\r' -> append("\\r")
                '\t' -> append("\\t")
                else -> append(char)
            }
        }
        append('"')
    }
}

val tmdbAccessTokenProvider = providers.gradleProperty("TMDB_ACCESS_TOKEN")
    .orElse(providers.environmentVariable("TMDB_ACCESS_TOKEN"))
    .orElse(
        providers.provider {
            val localPropertiesFile = rootProject.file("local.properties")
            if (!localPropertiesFile.isFile) {
                ""
            } else {
                Properties().apply {
                    localPropertiesFile.inputStream().use(::load)
                }.let { properties ->
                    properties.getProperty("TMDB_ACCESS_TOKEN")
                        ?: properties.getProperty("tmdb.token", "")
                }
            }
        }
    )

val generatedSecretsDir = layout.buildDirectory.dir("generated/source/secrets/commonMain/kotlin")

val generateSecrets by tasks.registering(GenerateSecretsTask::class) {
    tmdbAccessToken.set(tmdbAccessTokenProvider)
    outputDirectory.set(generatedSecretsDir)
}

kotlin {
    androidTarget {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }

    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "ComposeApp"
            isStatic = true
        }
    }

    sourceSets {
        commonMain {
            kotlin.srcDir(generatedSecretsDir)
        }

        androidMain.dependencies {
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.androidx.activity.compose)

            implementation(libs.ktor.client.okhttp)

            implementation(libs.kotlinx.coroutines.android)
        }
        commonMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)

            implementation(libs.navigation.compose)

            implementation(libs.kotlinx.serialization.json)

            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.ktor.client.auth)
            implementation(libs.ktor.client.logging)

            implementation(libs.kotlinx.coroutines.core)

            implementation(libs.coil.compose)
            implementation(libs.coil.network.ktor3)

            implementation(libs.koin.compose)
            implementation(libs.koin.compose.viewmodel)
            implementation(libs.koin.compose.viewmodel.navigation)
            implementation(libs.koin.core)

            implementation(libs.eva.icons)

            implementation(libs.kotlinx.datetime)

            implementation(libs.compose.webview.multiplatform)
        }

        iosMain.dependencies {
            implementation(libs.ktor.client.darwin)
        }

        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}

tasks.matching { task ->
    task.name.startsWith("compile") && task.name.contains("Kotlin")
}.configureEach {
    dependsOn(generateSecrets)
}

android {
    namespace = "com.example.movies"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "com.example.movies"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    debugImplementation(libs.compose.uiTooling)
}
