plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.koin.compiler)
    application
}

group = "NoMathExpectation.NMEBoot"
version = "2.0"

repositories {
    mavenCentral()
    maven("https://libraries.minecraft.net")
}

dependencies {
    testImplementation(kotlin("test"))
    testImplementation(libs.kotlinx.coroutines.test)

    // datetime
    implementation(libs.kotlinx.datetime)

    // reflect
    implementation(kotlin("reflect"))

    // logging
    implementation(libs.kotlin.logging)
    runtimeOnly(libs.log4j.api)
    runtimeOnly(libs.log4j.core)
    runtimeOnly(libs.log4j.slf4j2.impl)
    runtimeOnly(libs.slf4j.api)

    // brigadier
    implementation(libs.brigadier)

    // serialization
    implementation(libs.kotlinx.serialization.json)

    // KStore
    implementation(libs.kstore.core)
    implementation(libs.kstore.file)

    // ktor
    implementation(libs.ktor.client.core)
    implementation(libs.ktor.client.cio)
    implementation(libs.ktor.client.content.negotiation)
    implementation(libs.ktor.client.resources)
    implementation(libs.ktor.serialization.kotlinx.json)
    implementation(libs.ktor.network)

    // simbot
    implementation(libs.simbot.core)
    compileOnly(libs.simbot.common.annotations)
    implementation(libs.simbot.component.onebot.v11.core)
    implementation(libs.simbot.component.kook.core)
    implementation(libs.simbot.component.qq.core)

    // kotter
    implementation(libs.kotter)
    testImplementation(libs.kotterx.test.support)

    // scripting
    implementation(project(":scripting-data"))

    // koin
    implementation(platform(libs.koin.bom))
    implementation(libs.koin.core)
    implementation(libs.koin.annotations)

    // exposed
    implementation(libs.exposed.core)
    implementation(libs.exposed.jdbc)
    implementation(libs.exposed.r2dbc)
    implementation(libs.exposed.dao)
    implementation(libs.exposed.kotlin.datetime)
    implementation(libs.sqlite.jdbc)
    implementation(libs.postgresql)
    implementation(libs.r2dbc.postgresql)
    implementation(libs.hikaricp)
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(11)
}

application {
    mainClass = "NoMathExpectation.NMEBoot.MainKt"
}
