import kotlinx.benchmark.gradle.JvmBenchmarkTarget

plugins {
    kotlin("multiplatform") version "2.5.255-SNAPSHOT"
    id("org.jetbrains.kotlinx.benchmark") version "0.5.0-SNAPSHOT"
}

group = "org.jetbrains.kotlinx"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    mavenLocal()
}

kotlin {
    jvmToolchain(17)
    jvm()
    macosArm64()
    js { nodejs() }
    wasmJs { nodejs() }

    sourceSets {
        val commonMain by getting {
            dependencies {
                implementation("org.jetbrains.kotlinx:kotlinx-benchmark-runtime:0.5.0-SNAPSHOT")
            }
        }
    }
}

benchmark {
    targets {
        register("jvm") {
            this as JvmBenchmarkTarget
            // jmhVersion = "1.38-SNAPSHOT"
        }
        register("js")
        register("macosArm64")
        register("wasmJs")
    }
}
