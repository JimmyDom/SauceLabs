plugins {
    kotlin("jvm") version "2.0.20"
    id("io.qameta.allure") version "2.11.2"
    application
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("io.appium:java-client:8.5.1")
    implementation("org.seleniumhq.selenium:selenium-java:4.9.1")
    implementation(kotlin("stdlib"))
    implementation("org.testng:testng:7.8.0")
    testImplementation("io.qameta.allure:allure-kotlin-junit4:2.4.0")
    testImplementation ("org.junit.jupiter:junit-jupiter:5.9.3")
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(21)
}

application {
    mainClass.set("MainKt")
}