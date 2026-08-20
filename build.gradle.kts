import kotlinx.benchmark.gradle.JvmBenchmarkTarget

plugins {
    kotlin("jvm") version "2.5.255-SNAPSHOT"
    id("org.jetbrains.kotlinx.benchmark") version "0.4.17"
}

group = "org.jetbrains.kotlinx"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    mavenLocal()
}

dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-benchmark-runtime:0.4.17")
}

kotlin {
    jvmToolchain(17)
}

benchmark {
    targets {
        register("main") {
            this as JvmBenchmarkTarget
            // jmhVersion = "1.38-SNAPSHOT"
        }
    }
}
