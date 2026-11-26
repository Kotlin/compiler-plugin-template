pluginManagement {
    includeBuild("../build-logic-settings")
    includeBuild("../build-logic")
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}

plugins { id("devkit-included") }

rootProject.name = "gradle-plugin"
