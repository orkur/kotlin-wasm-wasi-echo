@file:OptIn(ExperimentalWasmDsl::class)

import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.undercouchDownload) apply false
}

buildscript {
    dependencies {
        // to extract `tar.xz`
        classpath("org.tukaani:xz:1.10")
    }
}

repositories {
    mavenCentral()
}

kotlin {
    wasmWasi {
        nodejs()
        binaries.executable()
    }

    sourceSets {
        wasmWasiTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}

tasks.register<Exec>("runWasm") {
    group = "application"
    description = "Compiles and runs the Kotlin/Wasm WASI application using Node.js"

    dependsOn("compileDevelopmentExecutableKotlinWasmWasiOptimize")
    standardInput = System.`in`

    commandLine(
        "node",
        "build/compileSync/wasmWasi/main/developmentExecutable/kotlin/kotlin-wasm-wasi-echo.mjs"
    )
}