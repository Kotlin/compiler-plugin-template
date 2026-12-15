package org.jetbrains.kotlin.compiler.plugin.template

import com.autonomousapps.kit.gradle.Plugin
import com.autonomousapps.kit.gradle.Repositories
import com.autonomousapps.kit.gradle.Repository
import org.jetbrains.kotlin.compiler.plugin.devkit.test.AbstractDevKitGradleProject
import org.jetbrains.kotlin.compiler.plugin.devkit.test.TEST_COMPILER_VERSION
import org.jetbrains.kotlin.compiler.plugin.devkit.test.pluginUnderTestVersion
import org.jetbrains.kotlin.tooling.core.toKotlinVersion

open class SimpleProject(multiplatform: Boolean = false) :
    AbstractDevKitGradleProject(multiplatform = multiplatform) {
    // TODO provide star import in build config
    override val defaultImports: List<String>
        get() =
            listOf(
                "org.jetbrains.kotlin.compiler.plugin.template.SomeAnnotation",
                "foo.bar.MyClass",
            )

    // TODO provide in build config
    override val pluginUnderTest: Plugin
        get() = Plugin("org.jetbrains.kotlin.compiler.plugin.template", pluginUnderTestVersion)

    override fun repositories(defaults: List<Repository>): Repositories {
        return super.repositories(defaults + Repository.MAVEN_LOCAL)
    }

    override fun StringBuilder.onBuildScript() {
        appendLine("java { targetCompatibility = JavaVersion.VERSION_1_8 }")
        appendLine(
            "kotlin { compilerOptions { jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_1_8 } }"
        )
    }

    override val extraGradleProperties: List<String>
        get() =
            super.extraGradleProperties +
                buildList {
                    // Incremental compilation with top-level-generating plugins is broken until 2.3.20
                    // See KT-82809
                    if (TEST_COMPILER_VERSION.toKotlinVersion() < KotlinVersion(2, 3, 20)) add("kotlin.incremental=false")
                }
}
