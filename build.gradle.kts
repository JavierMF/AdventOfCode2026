plugins {
    kotlin("jvm") version "2.4.21"
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}

tasks {
    wrapper {
        gradleVersion = "9.9.3"
    }
}
