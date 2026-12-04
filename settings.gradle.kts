pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}
plugins {
    // Lets Gradle download the JDK 17 toolchain automatically if it is missing.
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
}

rootProject.name = "KotlinPractice"
