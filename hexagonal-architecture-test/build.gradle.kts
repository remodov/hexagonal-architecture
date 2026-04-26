plugins {
    id("java-library")
    id("maven-publish")
}

val testVersion = libs.versions.hexagonal.architecture.test.get()

version = testVersion

java {
    withSourcesJar()
}

dependencies {
    api(project(":hexagonal-architecture-core"))
    api(libs.archunit.junit5)

    testImplementation(libs.junit.jupiter)
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation(libs.assertj.core)
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
    testLogging {
        events("passed", "skipped", "failed")
        showStandardStreams = true
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
    }
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])

            groupId = "ru.vikulinva"
            artifactId = "hexagonal-architecture-test"
            version = testVersion
        }
    }
}
