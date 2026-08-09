pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
        google()
    }
}

dependencyResolutionManagement {
    repositories {
        maven {
            url = uri("../ui/build/repo")
        }
        mavenLocal()
        mavenCentral()
        google()
    }
}

rootProject.name = "compose-core-consumer-fixture"
