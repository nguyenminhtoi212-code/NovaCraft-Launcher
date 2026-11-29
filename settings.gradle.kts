pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url = java.net.URI("https://jitpack.io") }
        maven { url = java.net.URI("https://maven.fabricmc.net/") }
    }
}

rootProject.name = "NovaCraft Launcher"
include(":app")
project(":app").projectDir = java.io.File(settingsDir, "app")
