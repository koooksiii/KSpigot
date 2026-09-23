An example for a Gradle build script of a project using KSpigot would be:

*(please note that the version in the following examples might be outdated)*

`build.gradle.kts`
```kotlin
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("jvm") version "2.4.20"
    id("io.papermc.paperweight.userdev") version "2.0.0-beta.23"
}

group = "your.group"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    paperweight.paperDevBundle("26.2.build.126-stable")
    implementation("net.axay:kspigot:26.2")
}

tasks {
    compileJava {
        options.encoding = "UTF-8"
        options.release.set(25)
    }
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_25
    }
}
```

`settings.gradle.kts`
```kotlin
rootProject.name = "projectname"

pluginManagement {
    repositories {
        gradlePluginPortal()
        maven("https://repo.papermc.io/repository/maven-public/")
    }
}
```
