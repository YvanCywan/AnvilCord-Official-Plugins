plugins {
    `java-library`
    id("anvilcord-plugins.maven-publish-conventions")
}

repositories {
    mavenCentral()
}

dependencies {
    compileOnly("io.github.yvancywan:anvilcord-discord:0.14.0")
}