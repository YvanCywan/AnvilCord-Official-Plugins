plugins {
    `kotlin-dsl`
}

repositories {
    gradlePluginPortal()
    mavenCentral()
}

dependencies {
    implementation("com.vanniktech:gradle-maven-publish-plugin:0.36.0")
    implementation("io.spring.gradle:dependency-management-plugin:1.1.7")
}

