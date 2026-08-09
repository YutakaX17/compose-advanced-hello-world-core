# Compose Advanced Hello World Core

Shared Compose Multiplatform application shell, design foundation, and feature
UI contracts for Advanced Hello World.

It contains no feature-specific screens, domain contracts, networking,
persistence, or Android entry point. Feature packages depend on this UI
foundation and `kmp-advanced-hello-world-core` independently.

The published API includes:

- light and dark color schemes, typography, spacing, and minimum touch targets;
- generated, localizable Compose resources;
- accessible loading, empty, error, pending, and retry states;
- an application shell and independently versioned feature UI factory contract.

## Build

Run:

```bash
./gradlew check
./gradlew publishAllPublicationsToLocalRepository
```

Production consumers resolve the immutable GitHub Packages version:

```kotlin
repositories {
    maven {
        url = uri("https://maven.pkg.github.com/YutakaX17/compose-advanced-hello-world-core")
        credentials {
            username = providers.gradleProperty("gpr.user").orNull
            password = providers.gradleProperty("gpr.key").orNull
        }
    }
}

dependencies {
    implementation(
        "io.github.yutakax17.advancedhelloworld:" +
            "compose-advanced-hello-world-core:0.1.0",
    )
}
```

Release tags publish signed Maven artifacts and attach an SPDX SBOM, SHA-256
checksums, and release metadata to a GitHub Release.
