import net.ltgt.gradle.errorprone.errorprone
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    id("java")
    kotlin("jvm") version "2.2.0"
    id("net.ltgt.errorprone") version "4.3.0" // https://github.com/tbroyer/gradle-errorprone-plugin
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

java {
	toolchain {
		// Usage of a recent javac version for compatibility with NullAway JSpecify mode
        languageVersion = JavaLanguageVersion.of(25)
	}
}

kotlin {
    jvmToolchain(25)
}

tasks.withType<JavaCompile> {
    options.errorprone  {
        disableAllChecks = true // Other error prone checks are disabled
        option("NullAway:OnlyNullMarked", "true") // Enable nullness checks only in null-marked code
        error("NullAway") // bump checks from warnings (default) to errors
        option("NullAway:JSpecifyMode", "true") // https://github.com/uber/NullAway/wiki/JSpecify-Support
    }
	options.release = 17
}

tasks.withType<KotlinCompile>().configureEach {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}

dependencies {
    implementation("org.jspecify:jspecify:1.0.0") // https://jspecify.dev/
    errorprone("com.google.errorprone:error_prone_core:2.42.0") // https://github.com/google/error-prone
    errorprone("com.uber.nullaway:nullaway:0.12.12") // https://github.com/uber/NullAway
    implementation(kotlin("stdlib-jdk8"))
}
