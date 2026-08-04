pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
        google()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        providers.gradleProperty("kmpCoreRepository").orNull?.let { repositoryPath ->
            maven {
                url = uri(repositoryPath)
            }
        }
        val githubPackagesUser =
            providers
                .gradleProperty("gpr.user")
                .orElse(providers.environmentVariable("GITHUB_ACTOR"))
                .orNull
        val githubPackagesToken =
            providers
                .gradleProperty("gpr.key")
                .orElse(providers.environmentVariable("GITHUB_TOKEN"))
                .orNull
        if (githubPackagesUser != null && githubPackagesToken != null) {
            maven {
                url = uri("https://maven.pkg.github.com/YutakaX17/kmp-advanced-hello-world-core")
                credentials {
                    username = githubPackagesUser
                    password = githubPackagesToken
                }
            }
        }
        mavenCentral()
        google()
    }
}

if (providers.gradleProperty("useLocalKmpCore").orNull == "true") {
    includeBuild("../kmp-advanced-hello-world-core") {
        dependencySubstitution {
            substitute(
                module(
                    "io.github.yutakax17.advancedhelloworld:" +
                        "kmp-advanced-hello-world-core",
                ),
            ).using(project(":core"))
        }
    }
}

rootProject.name = "compose-advanced-hello-world-core"
include(":ui")
