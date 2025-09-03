plugins {
  id("org.jetbrains.kotlin.jvm")
}

java {
  toolchain {
    languageVersion = JavaLanguageVersion.of(21)
  }
}

dependencies {
  testImplementation("org.junit.jupiter:junit-jupiter:5.12.1")

  // TODO: this is missing the engine
  testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
  useJUnitPlatform()
}
