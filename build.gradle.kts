plugins {
    base
}

group = "io.github.yvancywan"
version = gradle.startParameter.projectProperties["version"]
    ?: gradle.startParameter.projectProperties["verison"]
            ?: gradle.startParameter.projectProperties["anvilCordPluginsVersion"]
            ?: gradle.startParameter.projectProperties["anvilCordVersion"]
            ?: providers.environmentVariable("ANVILCORD_PLUGINS_VERSION").orNull
            ?: providers.environmentVariable("ANVILCORD_VERSION").orNull
            ?: providers.gradleProperty("version").orNull?.takeUnless { it.isBlank() || it == "0.0.0" }
            ?: providers.gradleProperty("verison").orNull?.takeUnless { it.isBlank() }
            ?: providers.gradleProperty("anvilCordPluginsVersion").orNull?.takeUnless { it.isBlank() }
            ?: providers.gradleProperty("anvilCordVersion").orNull?.takeUnless { it.isBlank() }
            ?: "0.0.1-SNAPSHOT"

description = "AnvilCord Plugins"

