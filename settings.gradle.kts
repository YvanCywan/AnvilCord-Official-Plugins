pluginManagement {
    includeBuild("build-logic")
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "AnvilCord-Official-Plugins"

include(
    "announcement",
    "dice-roll"
)