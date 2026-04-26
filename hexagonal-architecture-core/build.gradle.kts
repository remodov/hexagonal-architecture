plugins {
    id("java-library")
    id("maven-publish")
}

val coreVersion = libs.versions.hexagonal.architecture.core.get()

version = coreVersion

java {
    withSourcesJar()
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])

            groupId = "ru.vikulinva"
            artifactId = "hexagonal-architecture-core"
            version = coreVersion
        }
    }
}
