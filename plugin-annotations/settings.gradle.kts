pluginManagement {
    includeBuild("../gradle-plugin")
    includeBuild("../build-logic-settings")
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}

plugins { id("devkit-included") }

rootProject.name = "plugin-annotations"
