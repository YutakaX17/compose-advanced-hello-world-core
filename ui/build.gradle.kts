plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.jetbrains.compose)
    alias(libs.plugins.android.kmp.library)
    alias(libs.plugins.dependency.analysis)
    alias(libs.plugins.licensee)
    `maven-publish`
    signing
}

group = rootProject.group
version = rootProject.version

kotlin {
    explicitApi()
    compilerOptions {
        allWarningsAsErrors.set(true)
    }
    jvm()
    android {
        namespace = "io.github.yutakax17.advancedhelloworld.compose.core"
        compileSdk = 37
        minSdk = 24
        androidResources.enable = true
    }

    sourceSets {
        commonMain.dependencies {
            api(libs.advanced.hello.world.kmp.core)
            api(libs.compose.runtime)
            api(libs.compose.foundation)
            api(libs.compose.material3)
            api(libs.compose.resources)
        }
        commonTest.dependencies {
            implementation(kotlin("test"))
            implementation(libs.compose.ui.test)
        }
        jvmTest.dependencies {
            implementation(kotlin("test-junit"))
            implementation(libs.compose.desktop.linux)
        }
    }
}

compose.resources {
    publicResClass = true
    packageOfResClass = "io.github.yutakax17.advancedhelloworld.compose.core.resources"
    generateResClass = always
}

publishing {
    publications.withType<MavenPublication>().configureEach {
        pom {
            licenses {
                license {
                    name.set("MIT License")
                    url.set("https://opensource.org/license/mit")
                    distribution.set("repo")
                }
            }
        }
    }
    publications.named<MavenPublication>("kotlinMultiplatform") {
        artifactId = "compose-advanced-hello-world-core"
    }
    publications.named<MavenPublication>("jvm") {
        artifactId = "compose-advanced-hello-world-core-jvm"
    }
    repositories {
        maven {
            name = "local"
            url = uri(layout.buildDirectory.dir("repo"))
        }
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/YutakaX17/compose-advanced-hello-world-core")
            credentials {
                username = providers.environmentVariable("GITHUB_ACTOR").orNull
                password = providers.environmentVariable("GITHUB_TOKEN").orNull
            }
        }
    }
}

signing {
    val signingKey = providers.environmentVariable("SIGNING_KEY").orNull
    val signingPassword = providers.environmentVariable("SIGNING_PASSWORD").orNull
    if (signingKey != null && signingPassword != null) {
        useInMemoryPgpKeys(signingKey, signingPassword)
        sign(publishing.publications)
    }
}

licensee {
    allow("Apache-2.0")
    allowUrl("https://opensource.org/license/mit")
}

dependencyAnalysis {
    issues {
        onUnusedDependencies {
            exclude(libs.compose.runtime)
            exclude(libs.compose.foundation)
            exclude(libs.compose.material3)
            exclude(libs.compose.ui.test)
            exclude(libs.compose.desktop.linux)
            exclude("org.jetbrains.compose.hot-reload:hot-reload-runtime-api")
        }
        onUsedTransitiveDependencies {
            exclude("io.github.yutakax17.advancedhelloworld:core-android")
            exclude("androidx.compose.foundation:foundation-layout")
            exclude("androidx.compose.foundation:foundation")
            exclude("androidx.compose.material3:material3")
            exclude("androidx.compose.runtime:runtime")
            exclude("androidx.compose.runtime:runtime-desktop")
            exclude("androidx.compose.ui:ui-graphics")
            exclude("androidx.compose.ui:ui-text")
            exclude("androidx.compose.ui:ui-unit")
            exclude("androidx.compose.ui:ui")
            exclude("org.jetbrains.compose.components:components-resources-desktop")
            exclude("org.jetbrains.compose.foundation:foundation-desktop")
            exclude("org.jetbrains.compose.foundation:foundation-layout-desktop")
            exclude("org.jetbrains.compose.material3:material3-desktop")
            exclude("org.jetbrains.compose.runtime:runtime-desktop")
            exclude("org.jetbrains.compose.ui:ui-desktop")
            exclude("org.jetbrains.compose.ui:ui-graphics-desktop")
            exclude("org.jetbrains.compose.ui:ui-test-desktop")
            exclude("org.jetbrains.compose.ui:ui-text-desktop")
            exclude("org.jetbrains.compose.ui:ui-unit-desktop")
            exclude("org.jetbrains.kotlinx:kotlinx-coroutines-test")
        }
    }
}
