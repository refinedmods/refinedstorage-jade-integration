plugins {
    id("com.refinedmods.refinedarchitect.fabric")
}

repositories {
    maven {
        name = "Refined Storage"
        url = uri("https://maven.creeperhost.net")
        content {
            includeGroup("com.refinedmods.refinedstorage")
        }
    }
    maven {
        name = "ModMenu"
        url = uri("https://maven.terraformersmc.com/")
    }
    maven {
        name = "Cloth Config"
        url = uri("https://maven.shedaniel.me/")
    }
    maven {
        name = "Modrinth"
        url = uri("https://api.modrinth.com/maven")
        content {
            includeGroup("maven.modrinth")
        }
    }
}

refinedarchitect {
    modId = "refinedstorage_jade_integration"
    fabric()
    publishing {
        maven = true
        curseForge = "1907309"
        curseForgeRequiredDependencies = listOf("fabric-api", "refined-storage", "jade")
        modrinth = "bfp0vE1c"
        modrinthRequiredDependencies = listOf("fabric-api", "refined-storage", "jade")
    }
}

base {
    archivesName.set("refinedstorage-jade-integration-fabric")
}

val refinedstorageVersion: String by project
val jadeVersion: String by project

val commonJava by configurations.existing
val commonResources by configurations.existing

dependencies {
    compileOnly(project(":refinedstorage-jade-integration-common"))
    commonJava(project(path = ":refinedstorage-jade-integration-common", configuration = "commonJava"))
    commonResources(project(path = ":refinedstorage-jade-integration-common", configuration = "commonResources"))
    api("com.refinedmods.refinedstorage:refinedstorage-fabric:${refinedstorageVersion}")
    compileOnlyApi("maven.modrinth:jade:${jadeVersion}+fabric")
    runtimeOnly("maven.modrinth:jade:${jadeVersion}+fabric")
}
