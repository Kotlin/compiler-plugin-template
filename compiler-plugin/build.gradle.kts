plugins {
    id("devkit.compiler")
}

pluginDevKit {
    useSimplifiedSourceSetLayout()

    versionHierarchy {
        splitDev(2, 3, 20, "TopLevelGenerartionSupportedInKlib")
    }
    componentRegistrar =
        "org.jetbrains.kotlin.compiler.plugin.template.SimplePluginComponentRegistrar"
    commandLineProcessor =
        "org.jetbrains.kotlin.compiler.plugin.template.SimpleCommandLineProcessor"
}
