package org.jetbrains.kotlin.compiler.plugin.template

import org.jetbrains.kotlin.compiler.plugin.devkit.BetaAndRc
import org.jetbrains.kotlin.compiler.plugin.devkit.DevKitPropertiesDsl

fun DevKitPropertiesDsl<*>.config() {
    cliVersions("2.2.0", betaAndRc = BetaAndRc.LATEST)
    ideaVersions("251", includeRc = true, includeEap = true)
    useLatestBootstrap()
    companionLibrary("plugin-annotations")
}
