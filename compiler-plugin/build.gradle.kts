plugins {
    id("devkit.compiler")
}

pluginDevKit {
    versionHierarchy {
        splitDev(2, 3, 20)
    }
    componentRegistrar =
        "org.jetbrains.kotlin.compiler.plugin.template.SimplePluginComponentRegistrar"
    commandLineProcessor =
        "org.jetbrains.kotlin.compiler.plugin.template.SimpleCommandLineProcessor"
}
