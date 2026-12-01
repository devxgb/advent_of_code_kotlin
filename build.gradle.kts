plugins {
    kotlin("jvm") version "2.4.21"
    id("com.diffplug.spotless") version "7.0.0.BETA4"
    id("org.example.aoc")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
    testImplementation("org.junit.jupiter:junit-jupiter:6.1.3")
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_25)
    }
}

spotless {
    kotlin {
        ktfmt().googleStyle().configure {
            it.setMaxWidth(180)
            it.setBlockIndent(4)
        }
    }
}
