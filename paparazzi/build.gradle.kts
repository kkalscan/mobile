plugins {
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.paparazzi)
}

kotlin {
    androidTarget {
        compilations.all {
            compileTaskProvider.configure {
                compilerOptions {
                    jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
                }
            }
        }
    }

    sourceSets {
        androidMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.materialIconsExtended)
            implementation(compose.ui)
        }
        val androidUnitTest by getting {
            dependencies {
                implementation(libs.kotlin.test)
            }
        }
    }
}

android {
    namespace = "ru.kkalscan.paparazzi"
    // Paparazzi 1.3.5 does not support compileSdk 36 (cashapp/paparazzi#1877)
    compileSdk = 35
    defaultConfig {
        minSdk = libs.versions.android.minSdk.get().toInt()
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

val paparazziUiSources = layout.buildDirectory.dir("generated/paparazziUiSources")

val syncPaparazziUiSources by tasks.registering(Sync::class) {
    from(rootProject.file("composeApp/src/commonMain/kotlin")) {
        include("ru/kkalscan/app/theme/**")
        include("ru/kkalscan/app/ui/result/AddToDiaryProgressOverlay.kt")
    }
    into(paparazziUiSources)
}

kotlin.sourceSets.named("androidMain").configure {
    kotlin.srcDir(paparazziUiSources)
}

tasks.named("preBuild").configure {
    dependsOn(syncPaparazziUiSources)
}
