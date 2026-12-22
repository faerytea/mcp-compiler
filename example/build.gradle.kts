plugins {
    kotlin("jvm")
    id("application")
    alias(libs.plugins.ksp)
    // Needed for complex obects only
    alias(libs.plugins.kotlinPluginSerialization)
}

group = "name.faerytea.mcp"
version = "unspecified"

dependencies {
    // Complex object options:
    // Option 1: KSP-generated schema for complex objects
//    ksp("org.jetbrains.kotlinx:kotlinx-schema-ksp:0.6.0")
//    implementation("org.jetbrains.kotlinx:kotlinx-schema-annotations:0.6.0")
    // Option 2: Schema for complex objects is generated on-fly via kotlinx.serialization
    implementation("org.jetbrains.kotlinx:kotlinx-schema-generator-json-jvm:0.6.0")
    // Both options require kotlinx.serialization for JSON
    implementation(libs.kotlinxSerialization)

    compileOnly(project(":annotations"))
    ksp(project(":compiler"))
    val ktorVersion = "3.6.3"
    implementation("io.modelcontextprotocol:kotlin-sdk:0.16.0")
    implementation("io.ktor:ktor-serialization-kotlinx-json:${ktorVersion}")
    implementation("io.ktor:ktor-server-cio-jvm:${ktorVersion}")
    implementation("io.ktor:ktor-server-content-negotiation:${ktorVersion}")
    implementation("io.ktor:ktor-server-call-logging:${ktorVersion}")
    implementation("io.ktor:ktor-server-cors:${ktorVersion}")
    implementation("org.slf4j:slf4j-simple:2.0.20")
}

application {
    mainClass.set("name.faerytea.mcp.example.MainKt")
}

kotlin {
    jvmToolchain(17)
}

tasks.test {
    useJUnitPlatform()
}