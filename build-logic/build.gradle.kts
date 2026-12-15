plugins {
    `kotlin-dsl`
}

kotlin {
    // https://github.com/gradle/gradle/issues/40332
    compilerOptions {
        freeCompilerArgs.addAll(
            "-Xwarning-level=DEPRECATION_ERROR:disabled",
            "-Xwarning-level=ERROR_SEVERITY_CHANGED:disabled",
        )
    }
}

dependencies {
    implementation(libs.devkit.settings)
    implementation(libs.devkit.plugins)
    implementation(kotlin("gradle-plugin", libs.versions.kotlin.get()))
}
