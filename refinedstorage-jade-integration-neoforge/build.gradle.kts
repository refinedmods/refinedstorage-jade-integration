plugins {
    id("com.refinedmods.refinedarchitect.neoforge")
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
        name = "Modrinth"
        url = uri("https://api.modrinth.com/maven")
        content {
            includeGroup("maven.modrinth")
        }
    }
}

refinedarchitect {
    modId = "refinedstorage_jade_integration"
    neoForge()
    publishing {
        maven = true
        curseForge = "1907309"
        curseForgeRequiredDependencies = listOf("refined-storage", "jade")
        modrinth = "bfp0vE1c"
        modrinthRequiredDependencies = listOf("refined-storage", "jade")
    }
}

base {
    archivesName.set("refinedstorage-jade-integration-neoforge")
}

val refinedstorageVersion = providers.gradleProperty("refinedstorageVersion").get()
val jadeVersion = providers.gradleProperty("jadeVersion").get()

val commonJava = configurations.named("commonJava")
val commonResources = configurations.named("commonResources")

dependencies {
    compileOnly(project(":refinedstorage-jade-integration-common"))
    commonJava(project(path = ":refinedstorage-jade-integration-common", configuration = "commonJava"))
    commonResources(project(path = ":refinedstorage-jade-integration-common", configuration = "commonResources"))
    api("com.refinedmods.refinedstorage:refinedstorage-neoforge:${refinedstorageVersion}")
    compileOnlyApi("maven.modrinth:jade:${jadeVersion}+neoforge")
    runtimeOnly("maven.modrinth:jade:${jadeVersion}+neoforge")
}
