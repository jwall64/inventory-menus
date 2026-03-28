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

    implementation("me.lucko:fabric-permissions-api:0.7.0")

    implementation("dev.jwall64:databridge:0.11.0")
    implementation("dev.jwall64:pseudonym-minecraft:0.4.5-SNAPSHOT")


    // Gametest API modules
    val testApiModules = listOf(
        "fabric-gametest-api-v1",
        "fabric-registry-sync-v0"
    )
    for(mod in testApiModules) {
        gametestImplementation(fabricApi.module(mod, "${project.properties["fabric-api-version"]}"))
    }
}
