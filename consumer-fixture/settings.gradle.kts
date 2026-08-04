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
        maven {
            url = uri("../../kmp-advanced-hello-world-core/core/build/repo")
        }
        mavenCentral()
        google()
    }
}

rootProject.name = "compose-core-consumer-fixture"
