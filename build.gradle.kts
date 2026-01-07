plugins {
    // Kotlin support (JVM)
    kotlin("jvm") version "2.2.21"

    // Kotlin + Spring (open classes, proxies etc.)
    kotlin("plugin.spring") version "2.2.21"

    // Spring Boot plugin
    id("org.springframework.boot") version "4.0.1"

    // Manages dependency versions automatically
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com.prnl"
version = "0.0.1-SNAPSHOT"
description = "demo-cqrs-rice"

java {
    toolchain {
        // Java 17 is LTS & required by Spring Boot 4
        languageVersion = JavaLanguageVersion.of(17)
    }
}

repositories {
    // Central Maven repository
    mavenCentral()
}

dependencies {

    /* ---------------- SPRING CORE ---------------- */

    // Axon Framework for CQRS
    implementation("org.axonframework:axon-spring-boot-starter:4.10.0")

    // REST APIs (controllers)
    implementation("org.springframework.boot:spring-boot-starter-web")

    // Bean validation (@NotNull, @Email, etc.)
    implementation("org.springframework.boot:spring-boot-starter-validation")

    /* ---------------- DATABASE ---------------- */

    // MongoDB (used for EventStore + Read Projections)
    implementation("org.springframework.boot:spring-boot-starter-data-mongodb")

    /* ---------------- SECURITY ---------------- */

    // Spring Security (JWT )
    implementation("org.springframework.boot:spring-boot-starter-security")

    /* ---------------- KOTLIN + JSON ---------------- */

    // Kotlin reflection (required by Spring)
    implementation("org.jetbrains.kotlin:kotlin-reflect")

    // Jackson support for Kotlin data classes
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")

    /* ---------------- TESTING ---------------- */

    // JUnit 5 + Spring Test support
    testImplementation("org.springframework.boot:spring-boot-starter-test")
}

kotlin {
    compilerOptions {
        // Strict null-safety with Java
        freeCompilerArgs.addAll(
            "-Xjsr305=strict",
            "-Xannotation-default-target=param-property"
        )
    }
}

tasks.withType<Test> {
    // Use JUnit 5 platform
    useJUnitPlatform()
}
