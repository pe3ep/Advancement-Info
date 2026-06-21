plugins {
    id("net.fabricmc.fabric-loom") version "1.17-SNAPSHOT"
    id("com.modrinth.minotaur") version "2.+"
    id("com.matthewprenger.cursegradle") version "1.4.0"
}

repositories {
    maven {
        url = uri("https://maven.fabricmc.net/")
    }
    maven {
        url = uri("https://maven.terraformersmc.com/releases/")
    }
    maven {
        url = uri("https://maven.shedaniel.me/")
    }
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
    withSourcesJar()
}

base {
    archivesName.set("advancementinfo")
}

extra["projectVersion"] = "1.3.2"

version = "${extra["projectVersion"]}-${project.property("minecraft_version")}"

loom {
    accessWidenerPath.set(file("src/main/resources/advancementinfo.accesswidener"))
}

tasks.processResources {
    inputs.property("version", project.version)
    inputs.property("minecraft_version", project.property("minecraft_version"))
    inputs.property("loader_version", project.property("loader_version"))
    inputs.property("fabric_version", project.property("fabric_version"))

    filesMatching("fabric.mod.json") {
        expand(
            mapOf(
                "version" to project.version,
                "minecraft_version" to project.property("minecraft_version"),
                "loader_version" to project.property("loader_version"),
                "fabric_version" to project.property("fabric_version")
            )
        )
    }
}

dependencies {
    minecraft("com.mojang:minecraft:${project.property("minecraft_version")}")

    implementation("net.fabricmc:fabric-loader:${project.property("loader_version")}")
    implementation("net.fabricmc.fabric-api:fabric-api:${project.property("fabric_version")}")

    compileOnly("me.shedaniel.cloth:cloth-config-fabric:26.1.154")
    include("me.shedaniel.cloth:cloth-config-fabric:26.1.154")

    compileOnly("com.terraformersmc:modmenu:18.0.0-beta.1")
}

tasks.jar {
    from("LICENSE") {
        rename { "${it}_${base.archivesName.get()}" }
    }
    from("CREDITS.txt")
    from("README.md")
}

modrinth {
    projectId.set("betteradvancementinfo")
    versionName.set(base.archivesName.get())
    uploadFile.set(tasks.jar)
}