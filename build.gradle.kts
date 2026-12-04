plugins {
    kotlin("jvm") version "2.2.10"
}

kotlin {
    jvmToolchain(17)
}

// ./gradlew runFundamentals   -> Practice 1 (exercises 1-9)
// ./gradlew runIntermediate   -> Practice 2 (exercises 10-15)
// (Or just press the green Run arrow next to `fun main` in IntelliJ.)
tasks.register<JavaExec>("runFundamentals") {
    group = "application"
    classpath = sourceSets["main"].runtimeClasspath
    mainClass.set("fundamentals.FundamentalsKt")
}
tasks.register<JavaExec>("runIntermediate") {
    group = "application"
    classpath = sourceSets["main"].runtimeClasspath
    mainClass.set("intermediate.IntermediateKt")
}
