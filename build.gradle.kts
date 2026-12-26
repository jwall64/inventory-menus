import buildlogic.Utils

plugins {
    id("build.fabric")
    id("build.publish")
}

Utils.setupResources(project, rootProject, "fabric.mod.json")

dependencies {

    minecraft("com.mojang:minecraft:${project.properties["minecraft-version"]}")
    implementation("net.fabricmc:fabric-loader:${project.properties["fabric-loader-version"]}")

    compileOnly(libs.jetbrains.annotations)
 
    listOf(
        "fabric-lifecycle-events-v1"
    ).forEach { mod ->
        api(include(fabricApi.module(mod, "${project.properties["fabric-api-version"]}"))!!)
    }

    implementation("dev.jwall64:pseudonym-minecraft:0.4.7-SNAPSHOT")


    // Gametest API modules
    val testApiModules = listOf(
        "fabric-gametest-api-v1",
        "fabric-registry-sync-v0"
    )
    for(mod in testApiModules) {
        gametestImplementation(fabricApi.module(mod, "${project.properties["fabric-api-version"]}"))
    }
    gametestImplementation("dev.jwall64:databridge:0.13.0-SNAPSHOT")
}
