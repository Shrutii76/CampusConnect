// The content of this file was correct and included the necessary Google repository
pluginManagement {
    repositories {
        google() // THIS IS CRITICAL for KSP and other Google/Android plugins
        mavenCentral()
        gradlePluginPortal()
    }
}

// Ensure repositories for dependencies are also correct
dependencyResolutionManagement {
    // FIX: Use RepositoriesMode.PREFER_PROJECT to be compatible with latest Gradle versions
    repositoriesMode.set(RepositoriesMode.PREFER_PROJECT)
    repositories {
        google()
        mavenCentral()
    }
}
rootProject.name = "CampusConnect"
include(":app")
