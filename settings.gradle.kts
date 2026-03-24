pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS)  // ✅ FIXED
    repositories {
        google()
        mavenCentral()
        maven("https://jitpack.io")   // ✅ VERY IMPORTANT
    }
}

rootProject.name = "datavisualizationapp"
include(":app")