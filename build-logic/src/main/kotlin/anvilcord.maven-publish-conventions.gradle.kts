import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.api.publish.PublishingExtension
import org.gradle.api.publish.maven.MavenPublication
import org.gradle.api.tasks.javadoc.Javadoc
import org.gradle.external.javadoc.StandardJavadocDocletOptions
import org.gradle.jvm.toolchain.JavaLanguageVersion
import org.gradle.plugins.signing.SigningExtension

plugins {
    `maven-publish`
    signing
}

group = "io.github.yvancywan"
version = rootProject.version

plugins.withId("java") {
    extensions.configure<JavaPluginExtension> {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(25))
        }

        withSourcesJar()
        withJavadocJar()
    }

    tasks.withType<Javadoc>().configureEach {
        (options as StandardJavadocDocletOptions).addStringOption("Xdoclint:none", "-quiet")
    }

    extensions.configure<PublishingExtension> {
        publications {
            create<MavenPublication>("maven") {
                from(components["java"])

                groupId = project.group.toString()
                artifactId = project.name
                version = project.version.toString()

                pom {
                    name.set(project.name)
                    description.set(project.description.takeUnless { it.isNullOrBlank() } ?: rootProject.description)
                    url.set("https://github.com/yvancywan/AnvilCord-Official-Plugins")
                    licenses {
                        license {
                            name.set("MIT License")
                            url.set("https://opensource.org/license/mit/")
                            distribution.set("repo")
                        }
                    }
                    developers {
                        developer {
                            id.set("yvancywan")
                            name.set("Yvan Cywan")
                            email.set("yvan@studio-hebi.com")
                        }
                    }
                    scm {
                        connection.set("scm:git:git://github.com/yvancywan/AnvilCord-Official-Plugins.git")
                        developerConnection.set("scm:git:ssh://git@github.com/yvancywan/AnvilCord-Official-Plugins.git")
                        url.set("https://github.com/yvancywan/AnvilCord-Official-Plugins")
                    }
                }

                versionMapping {
                    usage("java-api") {
                        fromResolutionOf("runtimeClasspath")
                    }
                    usage("java-runtime") {
                        fromResolutionResult()
                    }
                }
            }
        }

        repositories {
            maven {
                name = "centralBundle"
                url = uri(layout.buildDirectory.dir("publishing/centralBundle"))
            }
        }
    }

    extensions.configure<SigningExtension> {
        val signingKey = findProperty("signingInMemoryKey")?.toString()
        val signingPassword = findProperty("signingInMemoryKeyPassword")?.toString()

        isRequired = gradle.startParameter.taskNames.any { taskName ->
            val task = taskName.substringAfterLast(':').lowercase()
            task.startsWith("publish") && !task.contains("mavenlocal")
        }

        if (!signingKey.isNullOrBlank()) {
            useInMemoryPgpKeys(signingKey, signingPassword)
        }

        sign(extensions.getByType<PublishingExtension>().publications.getByName("maven"))
    }
}
