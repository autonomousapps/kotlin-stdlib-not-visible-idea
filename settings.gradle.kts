import kotlinx.coroutines.runBlocking

rootProject.name = "process-builder"

pluginManagement {
  repositories {
    gradlePluginPortal()
    mavenCentral()
  }
}

buildscript {
  repositories {
    gradlePluginPortal()
    mavenCentral()
  }
  dependencies {
    classpath("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.0")
  }
}

plugins {
  id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
  repositoriesMode = RepositoriesMode.FAIL_ON_PROJECT_REPOS
  repositories {
    mavenCentral()
  }
}

include("app", "list", "utilities")

val result = providers.exec {
  commandLine("git", "status")
}

val output = result.standardOutput.asText.get().substringBefore(System.lineSeparator())
logger.quiet("git status => $output")

// val lines = runBlocking {
//   val process = ProcessBuilder("git status".split(' '))
//     .directory(rootDir)
//     .start()
//   process.waitFor()
//   process.inputStream.bufferedReader().readLines().first()
// }
//
// logger.quiet("git status => $lines")
