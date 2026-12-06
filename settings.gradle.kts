pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode = RepositoriesMode.FAIL_ON_PROJECT_REPOS
    repositories {
        google()
        mavenCentral()
        maven("https://jitpack.io") {
            content {
                includeGroupByRegex("com\\.github\\.Commit451\\..*")
            }
        }
        // This legacy dependency has not been republished to Maven Central.
        maven("https://jcenter.bintray.com") {
            content {
                includeModule("org.adw.library", "discrete-seekbar")
            }
        }
        maven("https://maven.fabric.io/public") {
            content {
                includeGroupByRegex("io\\.fabric\\..*")
                includeGroupByRegex("com\\.crashlytics\\..*")
            }
        }
    }
}

rootProject.name = "GeoTune"
include(":app")
